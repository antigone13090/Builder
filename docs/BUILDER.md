# Builder (FR) — Explications détaillées

## 1) Problème classique
Quand un objet a beaucoup de paramètres, tu te retrouves vite avec :
- un constructeur énorme,
- des appels `new` impossibles à relire,
- des erreurs d'ordre / d'oubli,
- des champs optionnels difficiles à gérer.

Exemple (mauvais) :
```java
new Sandwich("baguette", "poulet", true, false, true, Arrays.asList("salade","tomate"), Arrays.asList("mayo"), "XL");
```
Tu ne sais plus ce que vaut chaque `true/false`.

## 2) Idée du Builder
Le Builder sépare :
- **la construction** (étapes, options)
- **la représentation finale** (l’objet immuable)

Tu écris :
```java
Sandwich s = Sandwich.builder("baguette")
    .meat("poulet")
    .cheese("emmental")
    .addVeggie("salade")
    .addVeggie("tomate")
    .addSauce("mayo")
    .size("XL")
    .build();
```

## 3) Avantages
- **Lisibilité** : chaque option est nommée.
- **Sécurité** : tu peux imposer des champs obligatoires.
- **Immuabilité** : l’objet final peut être `final` et sûr.
- **Évolutif** : ajouter une option ne casse pas l’existant.

## 4) Structure utilisée ici
- `Sandwich` : classe finale (champs `final`, constructeur privé)
- `Sandwich.Builder` : classe de construction
- `Sandwich.builder(pain)` : point d’entrée (pain obligatoire)
- `build()` : fabrique l’objet final

## 5) À retenir
Le Builder est pertinent quand :
- beaucoup d’options,
- des paramètres facultatifs,
- besoin d’un objet final cohérent et simple à utiliser.
