# Pattern Builder — Explication détaillée (FR)

## 1) Intention
Construire un objet complexe **pas à pas**.
Évite des constructeurs avec 10 paramètres et rend la construction lisible.

## 2) Problème typique
Objet avec beaucoup d’options :
- certains champs obligatoires, d’autres facultatifs
- combinaisons nombreuses
Le constructeur devient illisible et source d’erreurs.

## 3) Principe
- Classe principale (ex: `Sandwich`)
- Classe `Builder` (souvent interne) avec méthodes chaînables :
  `bread(...)`, `meat(...)`, `addVeggie(...)`, `build()`

## 4) Dans ce projet
- `Sandwich` : produit final
- `Sandwich.Builder` : construit progressivement

## 5) Déroulé du run
- Construction “Simple”
- Construction “Custom”
- Construction “Veggie”
Affichage de l’objet construit

## 6) Avantages
- Lisibilité des constructions
- Paramètres optionnels simples
- Objet final souvent immutable (bonne pratique)

## 7) Inconvénients
- Ajoute une classe/structure builder
- Pour objets simples, c’est inutile

## 8) Erreurs classiques
- Builder qui laisse un objet incohérent (valeurs manquantes)
- Réutiliser le même builder sans reset (effets de bord)

