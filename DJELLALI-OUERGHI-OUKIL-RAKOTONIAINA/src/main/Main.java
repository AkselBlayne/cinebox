package main;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import factory.FactoryMedia;
import vues.VuePrincipale;

/**
 * Application CineBox.
 */
public class Main {

    public static void main(String[] args) {

// Initialise FactoryMedia
        System.out.println("[Initialisation des données FactoryMedia...]");
        FactoryMedia.initDonnees();

// Lance l'interface et throw une exception si l'application ne se lance pas
        SwingUtilities.invokeLater(() -> {
            try {
                VuePrincipale frame = new VuePrincipale();
                frame.setVisible(true);
                System.out.println("Démarrage de Cinebox...");
            } catch (Exception e) {
                System.err.println("[ERREUR] Impossible de lancer l'application : " + e.getMessage());  
            }
        });
    }
}

