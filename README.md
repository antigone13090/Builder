# Pattern Builder – Construction d'objets complexes (Sandwich)

## Objectif
Le **pattern Builder** sert à **construire un objet complexe étape par étape** tout en gardant une API lisible.
Tu évites :
- les constructeurs à 10 paramètres,
- les `new ...` illisibles,
- les objets incohérents (champs manquants, ordre de construction non respecté).

## Démo de ce dépôt
On construit un **Sandwich** via un `Sandwich.Builder` :
- pain (obligatoire)
- viande (optionnel)
- fromage (optionnel)
- légumes (optionnel, répétable)
- sauces (optionnel, répétable)
- taille (optionnel)

## Lancer
```bash
./gradlew run
```

## Fichiers
- `Sandwich.java` : l’objet final + builder interne
- `BuilderTestDrive.java` : démos de construction
- `docs/BUILDER.md` : explication détaillée (FR)
