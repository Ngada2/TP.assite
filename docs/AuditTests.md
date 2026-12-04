# Audit des tests

## Objectif

Vérifier que les tests d'annulation détectent l'absence de libération des places.

| Situation | Résultat |
|---|---|
| Code de référence (0f7a80b) | 36 tests réussis |
| Défaut volontaire (feb1ae3) | 36 tests, 3 échecs |
| main après PR #26 (4cb8d72) | 36 tests réussis |

Le défaut consistait à supprimer l'appel à retirerPassager dans Compagnie.annulerReservation(). Les tests qui ont détecté ce défaut sont :

- AnnulationValidationTest.annulationInexistanteEtRepetee
- CompagnieTest.annulationVolLibereLesPlaces
- CompagnieTest.reservationMultipleEtCapacite

Résultats : [référence](https://github.com/Ngada2/TP.assite/actions/runs/47321371113), [défaut](https://github.com/Ngada2/TP.assite/actions/runs/47321419675), [main](https://github.com/Ngada2/TP.assite/actions/runs/47321949747).

Le défaut a été introduit sur audit/annulation-siege uniquement, puis annulé par le commit 3029b7a. Il n'a jamais été intégré à main.

## Reproduire une recherche dans l'historique

Sur un clone local, avec un espace de travail propre, il est possible de retrouver le défaut en testant l'intervalle de commits :

```sh
git bisect start feb1ae3ec6effd594df60e9f69facae970a79737 0f7a80b55d2cd4e073a7611dc34213120cec9912
git bisect run mvn -q test
git bisect reset
```

Ces commandes sont un exercice de reproduction, pas le compte rendu d'une exécution de git bisect. L'annulation du défaut a été effectuée par un nouveau commit restaurant le contenu initial, sans réécriture de l'historique.
