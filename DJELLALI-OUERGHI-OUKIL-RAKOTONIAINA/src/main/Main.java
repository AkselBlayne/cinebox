package main;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import factory.FactoryMedia;
import vues.VuePrincipale;

/**
 * Point d'entrée principal de l'application CineBox.
 */
public class Main {

    public static void main(String[] args) {
        // 1. Activer le style moderne du système
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            System.out.println("[INFO] Look and Feel système non appliqué, utilisation de Swing standard.");
        }

// Initialise FactoryMedia
        System.out.println("[Initialisation des données FactoryMedia...]");
        FactoryMedia.initDonnees();

// Lance l'interface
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

