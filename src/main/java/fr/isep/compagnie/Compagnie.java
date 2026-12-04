package fr.isep.compagnie;

import java.io.IOException;
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.Duration;
import java.time.DateTimeException;
import java.util.Objects;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Compagnie {
    private final StockageCrud<Personne> personnes = new StockageCrud<>();
    private final StockageCrud<Aeroport> aeroports = new StockageCrud<>();
    private final StockageCrud<Avion> avions = new StockageCrud<>();
    private final StockageCrud<Vol> vols = new StockageCrud<>();
    private final StockageCrud<Reservation> reservations = new StockageCrud<>();
    private final GestionVols<Vol> gestionVols = new GestionVols<>(vols, Vol::marquerAnnule);
    private final GestionReservations<Reservation> gestionReservations =
            new GestionReservations<>(reservations, Reservation::marquerAnnulee);

    private final FlightApiClient api;

    public Compagnie() { this(new HttpFlightApiClient()); }

    public Compagnie(FlightApiClient api) { this.api = Objects.requireNonNull(api); }

    public boolean ajouterPersonne(Personne p) {
        if (p == null) return false;
        if (p instanceof Employe e && obtenirRole(e.getNumeroEmploye()) != null) return false;
        return personnes.ajouter(p.getIdentifiant(), p);
    }

    public Personne obtenirPersonne(String id) { return personnes.chercher(id); }
    public String obtenirRole(String numeroEmploye) {
        for (Personne p : personnes.lister()) {
            if (p instanceof Employe e && e.getNumeroEmploye().equals(numeroEmploye)) {
                return e.obtenirRole();
            }
        }
        return null;
    }
    public List<Personne> listerPersonnes() { return personnes.lister(); }

    public boolean ajouterAeroport(Aeroport a) {
        return a != null && aeroports.ajouter(a.getCode(), a);
    }
    public Aeroport obtenirAeroport(String code) { return aeroports.chercher(code); }
    public List<Aeroport> listerAeroports() { return aeroports.lister(); }

    public boolean ajouterAvion(Avion a) {
        return a != null && avions.ajouter(a.getImmatriculation(), a);
    }
    public Avion obtenirAvion(String id) { return avions.chercher(id); }
    public List<Avion> listerAvions() { return avions.lister(); }

    private boolean volValide(Vol v) {
        return v != null && !v.estAnnule()
                && obtenirAeroport(v.getOrigine().getCode()) == v.getOrigine()
                && obtenirAeroport(v.getDestination().getCode()) == v.getDestination();
    }

    public boolean planifierVol(Vol v) {
        return volValide(v) && vols.ajouter(v.getNumeroVol(), v);
    }

    public boolean planifierVol(List<Vol> liste) {
        if (liste == null || liste.isEmpty()) return false;
        Set<String> numeros = new HashSet<>();
        for (Vol v : liste) {
            if (!volValide(v) || obtenirVol(v.getNumeroVol()) != null
                    || !numeros.add(v.getNumeroVol())) return false;
        }
        for (Vol v : liste) planifierVol(v);
        return true;
    }

    public List<Vol> importFlights(Path fichier) throws IOException {
        return FichiersCsv.importFlights(this, fichier);
    }

    public void saveReservationFile(Path fichier, Reservation reservation) throws IOException {
        FichiersCsv.saveReservationFile(fichier, reservation);
    }

    public List<OffreVol> rechercherOffres(String origine, String destination) throws IOException {
        return api.rechercherVols(origine, destination);
    }

    public List<Vol> importerVolsDepuisApi(String origine, String destination, Duration duree)
            throws IOException {
        if (duree == null || duree.isZero() || duree.isNegative()) {
            throw new IllegalArgumentException("Durée positive obligatoire");
        }
        List<Vol> resultat = new ArrayList<>();
        for (OffreVol offre : rechercherOffres(origine, destination)) {
            if (offre == null || offre.depart() == null) continue;
            Aeroport dep = obtenirAeroport(offre.origine());
            Aeroport arr = obtenirAeroport(offre.destination());
            if (dep == null || arr == null) continue;
            try {
                LocalDateTime depart = LocalDateTime.parse(offre.depart());
                Vol vol = new Vol(offre.code(), dep, arr, depart, depart.plus(duree));
                if (planifierVol(vol)) resultat.add(vol);
            } catch (IllegalArgumentException | DateTimeException e) {
                // Ignorer les offres invalides.
            }
        }
        return resultat;
    }

    public Vol obtenirVol(String numero) { return gestionVols.obtenirVol(numero); }
    public List<Vol> listerVols() { return vols.lister(); }

    public List<Vol> planning(LocalDate date) {
        List<Vol> resultat = new ArrayList<>();
        for (Vol v : listerVols()) {
            if (!v.estAnnule() && v.getDateHeureDepart().toLocalDate().equals(date)) resultat.add(v);
        }
        resultat.sort((a, b) -> a.getDateHeureDepart().compareTo(b.getDateHeureDepart()));
        return resultat;
    }

    public boolean affecterAvion(String numeroVol) {
        Vol v = obtenirVol(numeroVol);
        if (v == null || v.estAnnule()) return false;
        return AffectationAvion.affecterVol(v, avions.lister(),
                (a, vol) -> a.getCapacite() >= vol.listingPassager().size()
                        && a.verifierDisponibilite(vol.getDateHeureDepart(), vol.getDateHeureArrivee(), vol),
                (vol, avion) -> vol.affecterAvion(avion));
    }

    private boolean chevauche(Vol v, LocalDateTime depart, LocalDateTime arrivee) {
        return !v.estAnnule() && depart.isBefore(v.getDateHeureArrivee())
                && v.getDateHeureDepart().isBefore(arrivee);
    }

    private boolean employeDisponible(Employe e, Vol cible, LocalDateTime depart, LocalDateTime arrivee) {
        for (Vol v : listerVols()) {
            if (v != cible && chevauche(v, depart, arrivee)
                    && (v.getPilote() == e || v.getCabine().contains(e))) return false;
        }
        return true;
    }

    public boolean affecterEquipage(String numeroVol, String idPilote, List<String> idsCabine) {
        Vol v = obtenirVol(numeroVol);
        Personne p = obtenirPersonne(idPilote);
        if (v == null || v.estAnnule() || !(p instanceof Pilote pilote)
                || idsCabine == null || idsCabine.isEmpty()) return false;
        LocalDateTime depart = v.getDateHeureDepart();
        LocalDateTime arrivee = v.getDateHeureArrivee();
        if (!employeDisponible(pilote, v, depart, arrivee)) return false;
        List<PersonnelCabine> equipe = new ArrayList<>();
        for (String id : idsCabine) {
            if (!(obtenirPersonne(id) instanceof PersonnelCabine cabine)
                    || equipe.contains(cabine)
                    || !employeDisponible(cabine, v, depart, arrivee)) return false;
            equipe.add(cabine);
        }
        v.remplacerEquipage(pilote, equipe);
        return true;
    }

    public boolean modifierVol(String numero, LocalDateTime depart, LocalDateTime arrivee) {
        Vol v = obtenirVol(numero);
        if (v == null || v.estAnnule() || depart == null || arrivee == null
                || !depart.isBefore(arrivee)) return false;
        if (v.getPilote() != null && !employeDisponible(v.getPilote(), v, depart, arrivee)) return false;
        for (PersonnelCabine p : v.getCabine()) {
            if (!employeDisponible(p, v, depart, arrivee)) return false;
        }
        return v.modifierVol(depart, arrivee);
    }

    private List<Vol> chercherVols(List<String> numeros) {
        if (numeros == null || numeros.isEmpty()) return null;
        List<Vol> resultat = new ArrayList<>();
        for (String numero : numeros) {
            Vol v = obtenirVol(numero);
            if (v == null || v.estAnnule() || resultat.contains(v)) return null;
            resultat.add(v);
        }
        return resultat;
    }

    public Reservation reserverVol(String numero, String idPassager, List<String> numeros) {
        if (numero == null || numero.isBlank() || obtenirReservations(numero.trim()) != null
                || !(obtenirPersonne(idPassager) instanceof Passager p)) return null;
        List<Vol> selection = chercherVols(numeros);
        if (selection == null) return null;
        for (Vol v : selection) if (!v.peutReserver(p)) return null;
        Reservation r = new Reservation(numero, p, selection);
        if (!reservations.ajouter(r.getNumeroReservation(), r)) return null;
        for (Vol v : selection) v.ajouterPassager(p);
        return r;
    }

    public Reservation obtenirReservations(String numero) {
        return gestionReservations.obtenirReservations(numero);
    }
    public List<Reservation> listerReservations() { return reservations.lister(); }

    public boolean modifierReservation(String numero, List<String> numeros) {
        Reservation r = obtenirReservations(numero);
        List<Vol> selection = chercherVols(numeros);
        if (r == null || r.estAnnulee() || selection == null) return false;
        List<Vol> anciens = r.getVols();
        Passager p = r.getPassager();
        for (Vol v : selection) {
            if (!anciens.contains(v) && !v.peutReserver(p)) return false;
        }
        for (Vol v : anciens) if (!selection.contains(v)) v.retirerPassager(p);
        for (Vol v : selection) if (!anciens.contains(v)) v.ajouterPassager(p);
        r.remplacerVols(selection);
        return true;
    }

    public boolean annulerReservation(String numero) {
        Reservation r = obtenirReservations(numero);
        if (r == null || r.estAnnulee()) return false;
        // Défaut volontaire pour vérifier la détection par les tests.
        return gestionReservations.annulerReservation(numero);
    }

    public boolean annulerVol(String numero) {
        Vol v = obtenirVol(numero);
        if (v == null || v.estAnnule()) return false;
        for (Reservation r : listerReservations()) {
            if (!r.estAnnulee() && r.getVols().contains(v)) annulerReservation(r.getNumeroReservation());
        }
        return gestionVols.annulerVol(numero);
    }

    public boolean modifierPersonne(String id, String nom, String adresse, String contact) {
        Personne p = obtenirPersonne(id);
        return p != null && p.modifierInfos(nom, adresse, contact);
    }

    public boolean modifierAeroport(String id, String nom, String ville, String description) {
        Aeroport a = obtenirAeroport(id);
        return a != null && a.modifierInfos(nom, ville, description);
    }

    public boolean modifierAvion(String id, String modele, int capacite) {
        Avion a = obtenirAvion(id);
        return a != null && a.modifierInfos(modele, capacite);
    }

    public boolean supprimerReservation(String numero) {
        Reservation r = obtenirReservations(numero);
        return r != null && r.estAnnulee() && reservations.supprimer(numero);
    }

    public boolean supprimerVol(String numero) {
        Vol v = obtenirVol(numero);
        if (v == null || !v.estAnnule()) return false;
        for (Reservation r : listerReservations()) if (r.getVols().contains(v)) return false;
        if (v.getAvion() != null) v.getAvion().retirerVol(v);
        return vols.supprimer(numero);
    }

    public boolean supprimerPersonne(String id) {
        Personne p = obtenirPersonne(id);
        if (p == null) return false;
        for (Reservation r : listerReservations()) if (r.getPassager() == p) return false;
        for (Vol v : listerVols()) {
            if (v.getPilote() == p || v.getCabine().contains(p)) return false;
        }
        return personnes.supprimer(id);
    }

    public boolean supprimerAvion(String id) {
        Avion a = obtenirAvion(id);
        return a != null && a.getVols().isEmpty() && avions.supprimer(id);
    }

    public boolean supprimerAeroport(String id) {
        Aeroport a = obtenirAeroport(id);
        if (a == null) return false;
        for (Vol v : listerVols()) if (v.getOrigine() == a || v.getDestination() == a) return false;
        return aeroports.supprimer(id);
    }
}
