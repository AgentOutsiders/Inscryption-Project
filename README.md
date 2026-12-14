# Inscryption — jeu de cartes en console

Projet étudiant réalisé en binôme sur un mois : une adaptation jouable en Java des combats de cartes d’Inscryption. Le dépôt conserve le sujet d’origine dans [`CONSIGNES.md`](CONSIGNES.md) ; ce README décrit l’application effectivement développée.

## Fonctionnalités

- Campagne de trois matchs contre un adversaire contrôlé par le programme.
- Plateau de combat à quatre colonnes, avec pioche, main, cartes et score.
- Actions au clavier pour piocher, poser une carte et choisir les cartes à sacrifier.
- Résolution des attaques en fin de tour et affichage d’un rapport de combat.
- Progression du deck entre les matchs, avec choix de carte et pierre sacrificielle.
- Cartes aux caractéristiques et coûts différents, ainsi que des effets spéciaux.

## Organisation du code

- `src/Main.java` lance la campagne.
- `src/engineContext/` contient le déroulement du jeu et la création des cartes.
- `src/cardsHierarchy/`, `src/playersContainers/` et `src/sigils/` regroupent les cartes, les joueurs et leurs effets.
- `src/view/GameView.java` gère l’affichage et les commandes dans le terminal.
- `tests/` contient les tests du moteur, de la création des cartes et de l’interface console.

## Lancement

Le point d’entrée est la classe `Main`. L’application se joue dans un terminal et lit les commandes saisies au clavier.
