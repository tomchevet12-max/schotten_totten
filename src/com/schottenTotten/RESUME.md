# Schotten-Totten : résumé des changements

## Fonctions ajoutées / modifiées

**Borne.java**
- `AjouterCarte` (modifiée) : retient qui a posé sa 3e carte en premier
- `getPremierComplet()` (ajoutée) : 1, 2 ou 0 si personne
- `getProprietaire()` / `setProprietaire()` (ajoutées) : propriétaire de la borne (0 si libre)
- `AfficherBorne` (modifiée, optionnel) : affiche le propriétaire

**Joueur.java**
- `getNumeroJoueur()` (ajoutée)

**JeuNormal.java**
- `CarteJouees` (modifiée) : devient `static`
- `CartesRestantes` (ajoutée) : cartes pas encore posées sur une borne
- `AdversaireGagne` (ajoutée) : l'adversaire bat-il le joueur avec cette combinaison ?
- `RevediquerBorne` (réécrite) : vérifie si un joueur peut revendiquer une borne
- `Gagnant` (ajoutée) : 1 ou 2 si victoire (5 bornes ou 3 adjacentes), 0 sinon

**Jeu.java**
- `Tour` (modifiée) : interdit de jouer sur une borne revendiquée, puis revendique les bornes libres possibles
- `main` (modifiée) : boucle jusqu'à un gagnant, affiche la victoire

**TestRevendication.java** (ajouté) : tests de `RevediquerBorne`

## Lancer le jeu (2 commandes)

```bash
javac -encoding UTF-8 -d bin $(find src -name "*.java")
java -cp bin com.schottenTotten.controller.Jeu
```

## Tester les revendications (1 commande)

```bash
javac -encoding UTF-8 -d bin $(find src -name "*.java") && java -cp bin com.schottenTotten.controller.TestRevendication
```

Résultat attendu : 7 lignes `OK`.


javac -encoding UTF-8 -d bin $(find src -name "*.java") && java -cp bin com.schottenTotten.controller.Jeu
