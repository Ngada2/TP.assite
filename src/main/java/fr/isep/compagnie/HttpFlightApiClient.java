package fr.isep.compagnie;

import com.fasterxml.jackson.databind.ObjectMapper;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

public class HttpFlightApiClient implements FlightApiClient {
    private final String baseUrl;
    private final String apiKey;
    private final OkHttpClient client = new OkHttpClient.Builder()
            .callTimeout(10, TimeUnit.SECONDS).build();
    private final ObjectMapper mapper = new ObjectMapper();

    public HttpFlightApiClient() {
        String url = System.getenv("FLIGHT_API_URL");
        baseUrl = url == null || url.isBlank() ? "http://localhost:8000" : url.trim();
        apiKey = System.getenv("FLIGHT_API_KEY");
    }

    @Override
    public List<OffreVol> rechercherVols(String origine, String destination) throws IOException {
        if (origine == null || destination == null || origine.isBlank() || destination.isBlank()) {
            throw new IllegalArgumentException("Codes d'aéroport obligatoires");
        }
        String dep = origine.trim().toUpperCase(Locale.ROOT);
        String arr = destination.trim().toUpperCase(Locale.ROOT);
        String url = baseUrl.endsWith("/") ? baseUrl + "flight-offers.json"
                : baseUrl + "/flight-offers.json";
        Request.Builder requete = new Request.Builder().url(url);
        if (apiKey != null && !apiKey.isBlank()) {
            requete.header("Authorization", "Bearer " + apiKey);
        }
        try (Response reponse = client.newCall(requete.build()).execute()) {
            if (!reponse.isSuccessful()) {
                throw new IOException("Erreur HTTP " + reponse.code());
            }
            ResponseBody corps = reponse.body();
            if (corps == null) throw new IOException("Réponse vide");
            OffreVol[] offres = mapper.readValue(corps.string(), OffreVol[].class);
            if (offres == null) throw new IOException("Liste d'offres absente");
            List<OffreVol> resultat = new ArrayList<>();
            for (OffreVol offre : offres) {
                if (offre != null && dep.equals(offre.origine()) && arr.equals(offre.destination())) {
                    resultat.add(offre);
                }
            }
            return resultat;
        }
    }
}
