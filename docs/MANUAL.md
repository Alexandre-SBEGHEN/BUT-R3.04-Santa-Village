# Le village du Père Noël

**Manuel d’utilisation**

Manal BARTAL, Kawthar CHAIB EDDOUR, Alexandre SBEGHEN

Ce manuel explique comment lancer la simulation et comment utiliser chacune des saisies qu’elle propose. Il se lit du premier scénario au dernier : chaque scénario reprend la partie là où le précédent l’a laissée, sauf mention contraire.

Une **action** est une dépense du Père Noël. Examiner et entretenir en coûtent une. Laisser passer le temps n’en coûte pas, et en rapporte.

Une **jauge** est un nombre compris entre 0 et 1. L’écran de jeu montre la satiété et l’énergie. L’examen d’un bâtiment montre aussi la magie.

## 1. Lancer la simulation

Le programme se lance depuis la racine du projet, avec Java 25. Deux arguments sont obligatoires : la superficie du village, en mètres carrés, puis sa capacité d’accueil, en nombre d’habitants.

```shell
./mvnw -q package -DskipTests
java -jar target/Santa-Village-v1.0.0-SNAPSHOT.jar 500 30
```

La superficie est un nombre réel strictement positif, avec un point comme séparateur décimal. La capacité est un nombre entier strictement positif. Pour le scénario livré avec le programme, elle doit valoir au moins 2 : deux visiteuses sont placées dans le dortoir. En dessous, le lancement s’interrompt.

Le terminal doit comprendre les couleurs et l’effacement ANSI. Pendant le générique, le curseur disparaît et aucune invite n’est affichée. Une frappe faite à ce moment reste en attente et sera lue comme le premier choix.

### Scénario 1. Ouvrir une partie

1. Lancer la commande ci-dessus avec `500` et `30`.
2. Attendre la fin du générique, environ 3,5 secondes. Le titre affiché est « LE VILLAGE DU PÈRE NOËL », puis « La nuit tombe. Le froid vous attend. »
3. Lire l’écran de jeu. Il est au jour 0, à 00 h, avec 0 action.

La partie contient alors trois bâtiments et deux visiteuses.

| Bâtiment affiché | Examen | État de départ |
|---|---|---|
| Dortoir | `Dormitory` | Fermé, propre, 167 m², deux places, réservé aux femmes |
| PlayArea | `PlayArea` | Ouvert, propre, 167 m², dix places, vide |
| Réserve | `Pantry` | Fermée, propre, 167 m², stock de départ |

*Tableau 1 – Bâtiments présents au lancement avec une superficie de 500*

La liste est triée par le nom affiché. Les numéros du choix de bâtiment suivent cet ordre : 1 pour le dortoir, 2 pour PlayArea, 3 pour la réserve. PlayArea est le nom affiché de l’aire de jeu.

Kawthar, 20 ans, et Manal, 19 ans, occupent le dortoir. Leur satiété et leur énergie valent 1,00. L’ordre des deux noms n’est pas fixé.

La réserve contient six aliments, chacun en quantité 5 : biscuit, chocolat chaud, guimauve, gruau d’avoine, sucre d’orge et bonbon.

La superficie affichée dans la liste est arrondie à l’entier. L’examen montre la valeur exacte, soit le tiers de la superficie demandée.

### Scénario 2. Refuser un lancement

1. Relancer le programme sans argument. Il affiche le titre, puis une ligne `Usage` qui rappelle les deux arguments, et il s’arrête.
2. Relancer avec une superficie nulle, négative, `NaN` ou un texte. Le message d’erreur est : « Veuillez entrer un nombre réel strictement positif pour la superficie ».
3. Relancer avec une superficie valide et une capacité nulle, négative ou décimale. Le message d’erreur est : « Veuillez entrer un nombre entier strictement positif pour la capacité ».

Une virgule décimale, par exemple `500,5`, est refusée. Le point est le seul séparateur accepté.

## 2. Lire l’écran

Après le générique, l’écran est effacé à chaque retour au menu. Trois blocs se succèdent.

Le bloc **Personnages** donne, pour chaque visiteuse, la satiété et l’énergie avec deux décimales.

Le bloc **Bâtiments** donne, pour chaque bâtiment, le nom affiché, la superficie arrondie et la propreté. Les trois libellés possibles sont `Propre`, `Acceptable` et `Sale`. Sous la réserve, les six aliments sont listés avec leur quantité.

Le menu rappelle le jour, l’heure et le nombre d’actions, puis propose les choix.

```text
Jour 0    ·    00h    ·    0 actions
  1  Examiner un bâtiment
  2  Entretenir un bâtiment
  3  Attendre des heures
  q  Quitter la nuit

  Entrée passe une heure sans dépenser d'action
  Choix :
```

*Figure 1 – Menu au premier écran*

Les espaces en début et en fin de ligne sont ignorés. Ainsi, `1` et ` 1 ` sont le même choix.

## 3. Laisser passer le temps

Une heure fait évoluer le village, puis avance l’horloge d’une heure. Vingt-quatre heures font passer au jour suivant, et l’heure affichée revient entre 00 h et 23 h.

Chaque heure produit quatre effets, sans les nommer à l’écran. Le résultat se lit au menu suivant.

- La satiété d’une visiteuse baisse de 0,10. Elle ne descend pas sous 0.
- L’énergie d’une visiteuse baisse de 0,10. Ce peut être la même personne. Elle ne descend pas sous 0.
- Un bâtiment autre que la réserve perd un niveau de propreté : `Propre`, puis `Acceptable`, puis `Sale`. La réserve reste propre.
- Un aliment de la réserve, tiré au sort, augmente de 1 à 5 unités.

Le Père Noël reçoit 3 actions par heure, sans dépasser 72. Au-delà, l’heure s’écoule encore, les jauges et la réserve changent, et le stock d’actions reste à 72.

Aucune de ces attentes ne dépense d’action.

### Scénario 3. Passer une heure

1. À l’invite `Choix :`, appuyer sur Entrée sans rien écrire.
2. Lire le menu suivant. L’horloge indique le jour 0 et 01 h. Le stock d’actions vaut 3.
3. Comparer les jauges, la propreté et le stock de la réserve avec l’écran précédent.

Toute autre saisie que `1`, `2`, `3` et `q` a le même effet qu’Entrée. `Q` en majuscule laisse donc passer une heure. Seul `q` en minuscule quitte la partie.

### Scénario 4. Attendre plusieurs heures

1. À l’invite `Choix :`, saisir `3`, puis valider.
2. À l’invite `Entrez un nombre d'heures à attendre :`, saisir `4`, puis valider.
3. Lire le menu. Quatre heures se sont écoulées. Si la partie était à 01 h avec 3 actions, elle est maintenant à 05 h avec 15 actions.

Une heure demandée vaut 0 lorsque le texte n’est pas un entier, ou lorsque l’entier n’est pas strictement positif. Le menu revient alors sans changement. Cette attente ne dépense pas d’action.

## 4. Examiner un bâtiment

Le choix `1` ouvre une seconde invite. Les bâtiments y sont numérotés dans le même ordre que la liste.

```text
CHOISIR UN BÂTIMENT
  1  Dortoir      167 m2    Propre
  2  PlayArea     167 m2    Propre
  3  Réserve      167 m2    Propre
  Choix :
```

*Figure 2 – Choix du bâtiment au début de la partie*

Un numéro illisible, nul ou supérieur au nombre de bâtiments ramène au menu. Aucune action n’est dépensée, et aucun message n’est affiché.

Si le numéro est valide et qu’aucune action n’est disponible, le programme affiche « Pas assez d'actions. », patiente 3,5 secondes, puis revient au menu. Le bâtiment n’est pas examiné. Il ne faut pas saisir pendant cette attente : la frappe serait lue comme le choix suivant.

Si une action est disponible, elle est dépensée, puis le compte rendu reste affiché. Aucune invite n’apparaît. Une ligne quelconque, y compris `q`, ramène au menu. Elle ne quitte pas la partie.

Le compte rendu annonce le type, la superficie exacte, la propreté sous la forme `GOOD`, `FAIR` ou `BAD`, puis `Ouvert : true` ou `Ouvert : false`. Pour un bâtiment qui peut recevoir des personnages, il donne le nombre d’occupants, puis, pour chacun, le nom, l’âge, le sexe, la faim, l’énergie et la magie. Le sexe est affiché `FEMALE` ou `MALE`. La ligne `Faim` reprend la satiété du menu : 1,00 signifie que la visiteuse n’a pas faim. La magie de départ vaut 0,00. Pour les autres bâtiments, la dernière ligne est : « Ce bâtiment ne peut pas accueillir des personnages. »

### Scénario 5. Examiner le dortoir

1. Arriver au menu avec au moins une action, par le scénario 3 ou le scénario 4.
2. Saisir `1`, puis valider.
3. Saisir `1`, puis valider. Le dortoir est le premier de la liste.
4. Lire le compte rendu. Le type est `Dormitory`, la propreté de départ est `GOOD`, et `Ouvert : false`. Deux occupantes sont décrites, Kawthar et Manal.
5. Appuyer sur Entrée pour revenir au menu. Le stock d’actions a diminué de 1.

### Scénario 6. Examiner la réserve

1. Depuis le menu, avec au moins une action, saisir `1`, puis valider.
2. Saisir `3`, puis valider.
3. Lire le compte rendu. Le type est `Pantry`, et la dernière ligne indique que ce bâtiment ne peut pas accueillir des personnages.
4. Appuyer sur Entrée pour revenir au menu.

Le stock détaillé des aliments reste celui du bloc **Bâtiments**, sur le menu. L’examen ne le répète pas.

## 5. Entretenir un bâtiment

Le choix `2` utilise la même liste numérotée. Un numéro refusé ramène au menu sans dépenser d’action.

Un bâtiment `Propre` est refusé avant toute dépense. Le menu revient sans message.

Un bâtiment `Acceptable` ou `Sale` dépense une action. Sans action disponible, le message « Pas assez d'actions. » s’affiche pendant 3,5 secondes, et l’entretien n’a pas lieu.

Après la dépense, trois réponses sont possibles. Elles restent affichées jusqu’à une ligne quelconque, comme après un examen.

| Situation | Message |
|---|---|
| Le bâtiment n’est pas `Sale` | Le bâtiment est suffisamment propre ! |
| Le bâtiment peut accueillir quelqu’un, et il n’est pas vide | Le bâtiment doit être vide. |
| Le bâtiment est `Sale`, et vide s’il peut accueillir | Le bâtiment est entretenu. |

*Tableau 2 – Réponses de l’entretien*

Seul le dernier cas remet le bâtiment à `Propre`. Le dortoir de cette partie reste occupé : même lorsqu’il est `Sale`, l’entretien répond qu’il doit être vide. La réserve ne se salit pas : le menu la refuse tant qu’elle est `Propre`.

### Scénario 7. Entretenir l’aire de jeu

1. Depuis le menu, appuyer sur Entrée, ou utiliser le choix `3`, jusqu’à ce que la ligne PlayArea affiche `Sale`. La salissure tombe au hasard sur le dortoir ou sur PlayArea, un niveau par heure. Plusieurs heures peuvent être nécessaires.
2. Vérifier qu’au moins une action est disponible. Sinon, laisser passer encore une heure.
3. Saisir `2`, puis valider.
4. Saisir `2`, puis valider. PlayArea est le deuxième bâtiment tant que les trois noms de départ sont présents.
5. Lire « Le bâtiment est entretenu. »
6. Appuyer sur Entrée. Au menu, PlayArea est de nouveau `Propre`, et une action a été consommée en plus de celles gagnées pendant l’attente.

### Scénario 8. Voir un entretien refusé

1. Attendre qu’un bâtiment affiche `Acceptable`. Le choix `2` sur ce bâtiment dépense une action, puis affiche : « Le bâtiment est suffisamment propre ! »
2. Appuyer sur Entrée. La propreté n’a pas changé.
3. Mener le dortoir jusqu’à `Sale`, puis choisir `2` et son numéro. Le message est : « Le bâtiment doit être vide. » L’action est tout de même dépensée.
4. Choisir `2`, puis le numéro d’un bâtiment encore `Propre`. Le menu revient aussitôt, sans message et sans dépense.

### Scénario 9. Agir sans action

1. Relancer une partie, et ne pas laisser passer d’heure. Le menu indique 0 action.
2. Saisir `1`, puis un numéro de bâtiment valide. Le message « Pas assez d'actions. » reste 3,5 secondes. Aucun compte rendu n’apparaît.
3. Revenir au menu et saisir `2`, puis le numéro d’un bâtiment qui n’est pas `Propre`. Le même message apparaît. S’il est encore `Propre`, le menu revient sans ce message.

## 6. Quitter

### Scénario 10. Quitter la nuit

1. À l’invite `Choix :` du menu, saisir `q`, puis valider.
2. Constater que le programme se termine. La partie n’est pas enregistrée.

`q` n’a cet effet qu’à cette invite. Pendant le compte rendu d’un examen ou d’une réponse d’entretien, une ligne `q` ne fait que rendre la main au menu.

## 7. Récapitulatif des saisies

| Moment | Saisie | Effet |
|---|---|---|
| Lancement | superficie, puis capacité | Crée le village, ou s’arrête avec un message |
| Menu | Entrée, ou tout texte autre que `1`, `2`, `3`, `q` | Passe une heure et donne 3 actions, dans la limite de 72 |
| Menu | `1`, puis un numéro | Examine, pour une action |
| Menu | `2`, puis un numéro | Tente un entretien, pour une action si le bâtiment n’est pas propre |
| Menu | `3`, puis un entier strictement positif | Passe autant d’heures, sans dépenser d’action |
| Menu | `q` | Quitte |
| Choix d’un bâtiment | texte ou numéro hors liste | Revient au menu sans dépense |
| Après un compte rendu | une ligne quelconque | Revient au menu |

*Tableau 3 – Toutes les saisies lues par le programme*
