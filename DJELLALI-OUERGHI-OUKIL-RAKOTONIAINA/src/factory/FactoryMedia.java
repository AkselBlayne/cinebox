package factory;

import cinebox.*;
import java.util.ArrayList;
import java.util.List;

public class FactoryMedia {

    private static List<Media> tousLesMedias = new ArrayList<>();
    private static List<Utilisateur> tousLesUtilisateurs = new ArrayList<>();

    public static void initDonnees() {
		
		tousLesMedias.clear();
		tousLesUtilisateurs.clear();

        creerCatalogue();
        creerUtilisateurs();
        interactions();
    }

    private static void creerCatalogue() {

        Film f1 = new Film("Inception", 2010, "Christopher Nolan", "SF",
                "Dom Cobb est un voleur...", 148);

        Film f2 = new Film("Parasite", 2019, "Bong Joon-ho", "Thriller",
                "Les quatre membres...", 132);

        tousLesMedias.add(f1);
        tousLesMedias.add(f2);

        Serie s1 = new Serie("Arcane", 2021, "Christian Linke", "Animation",
                "Dans la région de Piltover...", 1);

        s1.ajouteEpisode(new Episode(1, 1, "Welcome", 45));
        s1.ajouteEpisode(new Episode(1, 2, "Mystères", 40));

        tousLesMedias.add(s1);
    }

    private static void creerUtilisateurs() {

        Utilisateur u1 = new Utilisateur("Léa_Millet", "lea@mail.com");
        Utilisateur u2 = new Utilisateur("Thomas_Darle", "thomas@mail.com");

        tousLesUtilisateurs.add(u1);
        tousLesUtilisateurs.add(u2);
    }

    // ✅ VERSION CORRIGÉE
    private static void interactions() {

        if (tousLesUtilisateurs.size() < 2 || tousLesMedias.isEmpty()) {
            return;
        }

        Utilisateur thomas = tousLesUtilisateurs.get(0);
        Utilisateur lea = tousLesUtilisateurs.get(1);

        Media film1 = tousLesMedias.get(0);

        thomas.sAbonner(lea);

        if (!thomas.getMesListes().isEmpty()) {
            ListeMedia maListeVus = thomas.getMesListes().get(0);
            maListeVus.ajouterMedia(film1);
        }

        film1.getNoteMoyenne();
    }

    public static List<Media> getTousLesMedias() {
        return tousLesMedias;
    }

    public static List<Utilisateur> getTousLesUtilisateurs() {
        return tousLesUtilisateurs;
    }
}

//test