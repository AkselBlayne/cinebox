package factory;
import cinebox.*;
import java.util.ArrayList;
import java.util.List;

public class FactoryMedia {

    private static List<Media> tousLesMedias = new ArrayList<>();
    private static List<Utilisateur> tousLesUtilisateurs = new ArrayList<>();

    public static void initDonnees() {
    	
    	//initialisation des données dans l'ordre d'existence
       
    	creerCatalogue();      
        creerUtilisateurs();  
        interactions(); 
    }

    // Création Catalogue
   
    private static void creerCatalogue() {
        // Ajout de Films
      
    	Film f1 = new Film("Inception", 2010, "Christopher Nolan", "SF", "Dom Cobb est un voleur expérimenté dans l'art périlleux de l'extraction : sa spécialité consiste à s'approprier les secrets les plus précieux d'un individu, enfouis au plus profond de son subconscient, pendant qu'il rêve et que son esprit est particulièrement vulnérable. Très recherché pour ses talents dans l'univers trouble de l'espionnage industriel, Cobb est aussi devenu un fugitif traqué dans le monde entier. "
    			+ "Cependant, une ultime mission pourrait lui permettre de retrouver sa vie d'avant.", 148);
    	
        Film f2 = new Film("Parasite", 2019, "Bong Joon-ho", "Thriller", "Les quatre membres de la famille Ki-taek sont proches, mais sont au chômage et ont un avenir sombre."
        		+ "Le fils, Ki-woo, est recommandé par son ami pour un emploi de tuteur bien rémunéré, faisant naître l'espoir d'un revenu régulier. Portant les attentes de toute sa famille,"
        		+ " il passe une entrevue. En arrivant chez M. Park, propriétaire d'une société informatique internationale, Ki-woo rencontre Yeon-kyo, la belle demoiselle de la maison."
        		+ " Une série d'incidents imparables les attend..", 132);
        
        tousLesMedias.add(f1);
        tousLesMedias.add(f2);

        // Ajout série et 2 episodes
        
        Serie s1 = new Serie("Arcane", 2021, "Christian Linke", "Animation", "Dans la région utopique de Piltover. et le monde souterrain opprimé de Zaun, l'histoire suit l'origine ...", 1);
       
        s1.ajouteEpisode(new Episode(1, 1, "Welcome to the Playground", 45));
        s1.ajouteEpisode(new Episode(1, 2, "Some Mysteries...", 40));
             
        tousLesMedias.add(s1);
    }

    // Methode creer Utilisateurs
    private static void creerUtilisateurs() {
    
        Utilisateur u1 = new Utilisateur("Léa_Millet", "lea@mail.com");
        Utilisateur u2 = new Utilisateur("Thomas_Darle", "thomas@mail.com");

        tousLesUtilisateurs.add(u1);
        tousLesUtilisateurs.add(u2);
    }

    // Methode Interactions
   
    private static void interactions() {
        if (tousLesUtilisateurs.size() < 3 || tousLesMedias.isEmpty()) return;

        Utilisateur thomas = tousLesUtilisateurs.get(0);
        Utilisateur lea = tousLesUtilisateurs.get(1);
        Media film1 = tousLesMedias.get(0);

        // abonnement
        thomas.sAbonner(lea); 
        
        // ajout de medias dans une liste
        ListeMedia maListeVus = thomas.getMesListes().get(0); 
        maListeVus.ajouterMedia(film1);

        //Critiques
        
       // Critique c1 = new Critique(5, "Incroyable! ", lea , film1);
        //Critique c2 = new Critique(3, "Pas mal", thomas , film1);
        
		film1.getNoteMoyenne();
    }

    //Accesseurs
    public static List<Media> getTousLesMedias() { return tousLesMedias; }
    public static List<Utilisateur> getTousLesUtilisateurs() { return tousLesUtilisateurs; }
}