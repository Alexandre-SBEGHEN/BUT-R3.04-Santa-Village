# Étude de conception

**Le village du Père Noël et la colonie de lycanthropes**

Manal BARTAL, Kawthar CHAIB EDDOUR, Alexandre SBEGHEN

10 décembre 2026

## 1. Objet

Le projet réunit deux modèles dans la même application. Le village fait vivre des personnages dans des bâtiments, fait passer le temps et donne la main au Père Noël avec un budget d’actions. La colonie décrit des lycanthropes, leurs rangs, leurs hurlements, une meute et un couple α. Le menu de la partie ne pilote que le village.

## 2. Paquets

Le code est rangé par responsabilité, sous `fr.univ_amu.iut`. Les tests reprennent les mêmes paquets, sauf `food` et `simulation`.

```text
src
├── main
│   └── java
│       └── fr
│           └── univ_amu
│               └── iut
│                   ├── building
│                   │   ├── occupiable
│                   │   └── unoccupiable
│                   ├── character
│                   │   ├── creature
│                   │   │   └── lycanthrope
│                   │   │       └── colony
│                   │   └── humanoid
│                   ├── food
│                   ├── simulation
│                   └── time
└── test
    └── java
        └── fr
            └── univ_amu
                └── iut
                    ├── building
                    │   ├── occupiable
                    │   └── unoccupiable
                    ├── character
                    │   ├── creature
                    │   │   └── lycanthrope
                    │   │       └── colony
                    │   └── humanoid
                    └── time
```

- `character` porte le personnage, ses jauges et ses rôles. `humanoid` et `creature` séparent les deux familles. `lycanthrope` puis `colony` portent l’individu, la meute, le couple et le hurlement.
- `building` porte le bâtiment. `occupiable` accueille des personnages. `unoccupiable` n’en accueille pas.
- `food` porte les aliments.
- `time` porte l’horloge unique.
- `simulation` porte le village et le Père Noël.

## 3. Personnages

`Character` est abstraite. Elle porte le nom, le sexe, l’âge et trois jauges bornées de 0 à 1 : la satiété, l’énergie et la magie. Une valeur hors intervalle est ramenée à la borne la plus proche. Tout personnage peut se reposer, puisque `Character` implémente `Playable`.

`Humanoid` et `Creature` séparent les deux familles. Les rôles qui ne concernent pas tout le monde sont des interfaces.

- `SelfEntertainable` : le lutin et l’enfant visiteur.
- `Worker` : le lutin, l’elfe et la fée.
- `FantasticBeing` : le lutin, la fée, le bonhomme de neige, l’esprit du Nord et le lycanthrope.

Le renne est une créature sans rôle supplémentaire. Le lutin peut en outre être farceur : un indicateur l’active et l’éteint.

Les aliments sont l’enum `Food` : biscuit, chocolat chaud, guimauve, gruau d’avoine, sucre d’orge et bonbon. Chacun a un type, solide ou liquide, et une valeur nutritive.

## 4. Bâtiments

`Building` est abstraite. Elle porte l’ouverture, la superficie et la propreté. La propreté est l’enum `Cleanliness` : `Sale`, `Acceptable`, `Propre`. Un bâtiment naît propre. Une superficie qui n’est pas strictement positive est refusée.

`OccupiableBuilding` est générique sur le type d’occupant. Il tient la capacité et l’ensemble des occupants. `UniqueBuilding` marque un bâtiment dont une seule occurrence est admise dans le village.

- La maison du Père Noël est unique et n’accueille personne.
- La tour de l’horloge est unique, n’accueille personne, et lit un total de magie.
- Le dortoir est fermé, réservé aux humanoïdes, et n’accepte qu’un sexe.
- L’enclos est générique sur une espèce de créature.
- La confiserie accueille tout personnage.
- L’atelier accueille des humanoïdes, et restreint l’accueil aux lutins et aux fées.
- Le bureau de poste accueille des elfes.
- L’école de magie accueille des créatures.
- La boutique de jouets accueille des humanoïdes.
- L’aire de jeu est ouverte, accueille des créatures, et n’accepte que les êtres fantastiques.
- La réserve est fermée, unique, et son stock est une table qui associe chaque aliment à une quantité.

## 5. Temps et partie

`Time` est l’horloge unique, obtenue par `Time.get()`. Elle part du jour 0 et de l’heure 0. Vingt-quatre heures deviennent un jour.

`Village` porte la superficie maximale, la capacité maximale, les bâtiments et le Père Noël. Une heure affame un personnage de 0,10, fatigue un personnage de 0,10, fait perdre un niveau de propreté à un bâtiment autre que la réserve, et ajoute de 1 à 5 unités d’un aliment tiré au sort. Elle donne 3 actions, jusqu’à 72. L’horloge avance d’une heure.

Le menu propose cinq saisies. Examiner un bâtiment et demander son entretien coûtent une action. Attendre des heures, ou laisser passer une heure, n’en coûte pas. Quitter termine la partie. L’entretien ne remet un bâtiment à `Propre` que s’il est sale et, lorsqu’il peut accueillir, vide.

## 6. Colonie

`Lycanthrope` étend `Creature` et implémente `FantasticBeing`. Les caractéristiques de la colonie s’ajoutent donc à celles d’un personnage du village : la catégorie d’âge, la force, le facteur de domination, le rang, l’impétuosité et le niveau. Le niveau se calcule à partir de l’âge, de la force, du facteur de domination et du rang. L’absence de rang signifie un solitaire. Le sujet marque en italique que ces caractéristiques s’ajoutent aux caractéristiques communes, et qu’un hurlement est perçu de n’importe où : `Howl` le fixe dans son contrat, il s’entend de partout.

`AgeCategory` vaut au minimum jeune, adulte et vieux. `DominanceRank` ordonne les rangs de α jusqu’à ω. Plusieurs lycanthropes peuvent porter le même rang.

`Howl` et `HowlType` portent l’émission. `howl` crée un hurlement du type demandé. `hear` reçoit ce hurlement. La réaction selon le type n’est pas écrite. `dominate` est déclarée et retourne vide. `turnIntoHuman` est déclarée et ne transforme personne.

`Pack` est la meute. Elle occupe un seul bâtiment accueillant et agrège ses lycanthropes dans une liste ordonnée. Un lycanthrope quitte son ancienne meute quand il en rejoint une. `leavePack` et `remove` le rendent solitaire : sa meute et son rang deviennent vides. S’il appartenait au couple α, le couple est dissous et le partenaire qui reste passe au rang β.

`establishHierarchy` fonde la hiérarchie dès qu’un mâle adulte et une femelle adulte sont réunis. Les jeunes reçoivent le rang γ, les autres le rang β, puis le couple α est formé et les ω sont désignés. `formCouple` choisit la femelle adulte la plus forte, ou la plus haut niveau s’il y avait déjà un couple, et déchoit l’ancien couple. `decreaseRanks` fait perdre un rang à qui a un facteur de domination sous le seuil, sauf les α, les ω et le dernier de son sexe à porter ce rang. `declareOmegas` désigne ω les adultes hors couple dont la force est inférieure à la moitié de la force moyenne.

`AlphaCouple` réunit un mâle et une femelle adultes. `reproduce` produit de 1 à 7 jeunes. `launchReproduction` ne les ajoute à la meute que pendant la saison des amours, avec une probabilité d’un quart. Les jeunes prennent le rang γ, ou β s’il n’y a pas encore de β.

Aucune classe de colonie ne fait avancer son propre temps, et aucun type ne diffuse encore le hurlement aux autres lycanthropes.

## 7. Choix de langage

Les ensembles fermés sont des enums : le sexe, la propreté, les aliments, leur type, la catégorie d’âge, le rang et le type de hurlement.

`HashSet` tient les bâtiments du village et les occupants. `ArrayList` sert au tirage d’un bâtiment et au tri de la liste affichée. `LinkedHashSet` tient les lycanthropes d’une meute. Le parcours de ces collections se fait par `foreach`.

Une valeur refusée lève une exception : superficie, capacité, stock, membres du couple α, hurlement nul, meute sans adulte des deux sexes.

`Time.get()` est le singleton de l’horloge. La liste des bâtiments affichée est triée par le nom montré à l’écran. Le thread sert à la pause d’affichage et au tirage aléatoire des jeunes et de la saison des amours.

## 8. Diagrammes

Les sources PlantUML sont dans `docs/diagram/class/`. Les images sont dans `docs/images/`.

### Personnages

![Personnages, familles et rôles](images/character.png)

*Figure 1 – Personnages, familles et rôles. Source : [`character.puml`](diagram/class/character.puml).*

### Bâtiments

![Bâtiments, accueil et unicité](images/building.png)

*Figure 2 – Bâtiments, accueil et unicité. Source : [`building.puml`](diagram/class/building.puml).*

### Aliments

![Aliments](images/food.png)

*Figure 3 – Aliments. Source : [`food.puml`](diagram/class/food.puml).*

### Horloge

![Horloge](images/time.png)

*Figure 4 – Horloge. Source : [`time.puml`](diagram/class/time.puml).*

### Village

![Village, Père Noël et partie](images/simulation.png)

*Figure 5 – Village, Père Noël et partie. Source : [`simulation.puml`](diagram/class/simulation.puml).*

### Colonie

![Lycanthrope, meute, couple et hurlement](images/lycanthrope.png)

*Figure 6 – Lycanthrope, meute, couple et hurlement. Source : [`lycanthrope.puml`](diagram/class/lycanthrope.puml).*
