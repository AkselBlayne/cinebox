package main;

import cinebox.Media;
import cinebox.Serie;
import cinebox.Utilisateur;
import factory.FactoryMedia;

public class Main {

    public static void main(String[] args) {
  
        System.out.println("Initialisation des donnees..");
        FactoryMedia.initDonnees();
        
    
        System.out.println("--Affichage Catalogue--");

        for (Media m : FactoryMedia.getTousLesMedias()) {
            
            System.out.println(m);
            
            if (m instanceof Serie) {
                Serie s = (Serie) m;
                System.out.println("   -> Episodes : " + s.getEpisodes());
            }
        }

        // Affichage utilisateurs
        System.out.println("--Affichage Utilisateurs--");
       

        for (Utilisateur u : FactoryMedia.getTousLesUtilisateurs()) {
            System.out.println("Profil : " + u.getPseudo() + " (" + u.getMail() + ")");
           //Methodes getAbonnements manquantes 
            // System.out.println("   Abonnements : " + u.getAbonnements().size() + " personne(s) suivie(s)");
        }
 
    }
}