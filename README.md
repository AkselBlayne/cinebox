Groupe GH4
CINEBOX - Tests unitaires

I) Répartition 

Leila Djellali :
- Classe Film : calculMoyenneScore
- Classe Série : ajouteEpisode, calculMoyenneScore


Anjaratiana Rakotoniaina :
- Classe Media : actualiserNoteMoyenne, ajouterNote, calculMoyenneNotes

Soulaiman Ouerghi
- Classe utilisateur : s'abonner, se désabonner
- Classe critique : editCommentaire


II) Comment ouvrir le projet sur Eclipse ?
1) Cloner le dépôt Git : git clone https://git.iut-orsay.fr/coukil/s2-sae-dev-app-gh4.git
2) Ouvrir Eclipse
3) Aller dans : File > Open Projects
4) Sélectionner le dossier du projet

III) Lancer les tests unitaires

1) Vérifier que le dossier test est bien ajouté au projet. Si ce n'est pas le cas, l'ajouter.
2) Activer les assertions Java : aller dans Run > Run Configurations > Arguments.
3) Dans VM Arguments, ajouter : -ea
4) Lancer les tests en ouvrant une classe de test(ex : MediaTest.java) puis Run
