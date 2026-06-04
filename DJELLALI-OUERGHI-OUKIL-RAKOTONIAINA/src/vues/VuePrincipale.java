package vues;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import cinebox.Media;

/**
 * Fenêtre principale avec barre de navigation bordeaux 
 * author{Oukil Celia}
 */
public class VuePrincipale extends JFrame {
	
    //couleurs
    public static final Color ROSE = new Color(161, 43, 66); // #A12B42 rose bordeaux
    public static final Color BACKGROUND = new Color(248, 245, 247); // #F8F5F7 fond clair

    private CardLayout cardLayout;
    private JPanel panelContenu; // Zone dynamique qui affiche les écrans

// Les vues enfants de la vue principale : Meme mécanisme d'héritage que les classes abstraites mais n'est pas abstraite en elle meme: JPanel est une classe instanciable (différente des classes abstraites)
    
    private VueCatalogueMedia vueCatalogue;
    private VueDetailMedia vueDetail;

    public VuePrincipale() {
        setTitle("CineBox");
        setSize(1100, 750);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

// --- 1. BARRE DE NAVIGATION 
        JPanel navbar = new JPanel(new BorderLayout());
        navbar.setBackground(ROSE);
        navbar.setPreferredSize(new Dimension(getWidth(), 65));
        navbar.setBorder(new EmptyBorder(10, 20, 10, 20));

// ---------Logo Cinebox--------------
        
// Charge le fichier puis redimensionne le logo avec imageScaled
//puis création du JLabel qui passe l'image redimensionnée
        
        JLabel lblLogo;
        ImageIcon logoIcon = new ImageIcon("./images/cinebox-logo.png");      
        Image imageScaled = logoIcon.getImage().getScaledInstance(130, 40, Image.SCALE_SMOOTH);        
        lblLogo = new JLabel(new ImageIcon(imageScaled));    
        navbar.add(lblLogo, BorderLayout.WEST);
 
            
        // Ajout du JLabel'lblLogo' à gauche de la navbar (JPanel)
        

//Navigation
        
        JPanel menuPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 5));
        menuPanel.setOpaque(false);

//création puis ajout des boutons sur la page
        
        JButton btnAccueil = creerBoutonMenu("Accueil");
        JButton btnCatalogue = creerBoutonMenu("Catalogue");
        JButton btnListes = creerBoutonMenu("Mes Listes");
        JButton btnSocial = creerBoutonMenu("Social");
        JButton btnProfil = creerBoutonMenu("Mon Profil");

        menuPanel.add(btnAccueil);
        menuPanel.add(btnCatalogue);
        menuPanel.add(btnListes);
        menuPanel.add(btnSocial);
        menuPanel.add(btnProfil);
        navbar.add(menuPanel, BorderLayout.EAST);

        //ajout de la navbar en haut
        
        add(navbar, BorderLayout.NORTH); 

// --- component contenant card layout
        cardLayout = new CardLayout();
        panelContenu = new JPanel(cardLayout);
        panelContenu.setBackground(BACKGROUND);

        // Instanciation des vues
        vueCatalogue = new VueCatalogueMedia(this);
        vueDetail = new VueDetailMedia(this);

        // Ajout des vues dans le CardLayout
        panelContenu.add(vueCatalogue, "CATALOGUE");
        panelContenu.add(vueDetail, "DETAIL");

        // Ecrans placeholder -- a modifier en fonction des vues?
        panelContenu.add(creerEcranPlaceholder("Accueil - Bienvenue sur CineBox !"), "ACCUEIL");
        panelContenu.add(creerEcranPlaceholder("Mes Listes "), "LISTES");
        panelContenu.add(creerEcranPlaceholder("Social / Abonnements "), "SOCIAL");
        panelContenu.add(creerEcranPlaceholder("Mon Profil"), "PROFIL");

        add(panelContenu, BorderLayout.CENTER);

        // --- Navigation
        btnAccueil.addActionListener(e -> cardLayout.show(panelContenu, "ACCUEIL"));
        btnCatalogue.addActionListener(e -> {
            vueCatalogue.chargerCartesMedias(); // recharge à jour
            cardLayout.show(panelContenu, "CATALOGUE");
        });
        btnListes.addActionListener(e -> cardLayout.show(panelContenu, "LISTES"));
        btnSocial.addActionListener(e -> cardLayout.show(panelContenu, "SOCIAL"));
        btnProfil.addActionListener(e -> cardLayout.show(panelContenu, "PROFIL"));

        // Écran par défaut au démarrage : Accueil
        cardLayout.show(panelContenu, "ACCUEIL");
    }

    /**
     * Crée les boutons sur la barre de navigation reliant aux autres pages
     */
    
    private JButton creerBoutonMenu(String texte) {
        JButton btn = new JButton(texte);
        btn.setFont(new Font("Arial", Font.BOLD, 14));
        btn.setForeground(Color.WHITE);
        btn.setContentAreaFilled(false);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return btn;
    }

    /**
     * Crée un pannel simple avec un texte au milieu pour les onglets non programmés 
     * (placeholder en attendant les images).
     */
    private JPanel creerEcranPlaceholder(String titre) {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(BACKGROUND);
        JLabel label = new JLabel(titre);
        label.setFont(new Font("Arial", Font.BOLD, 18));
        label.setForeground(new Color(100, 100, 100));
        panel.add(label);
        return panel;
    }

    /**
     * Affiche la fiche détaillée d'un média et bascule sur un autre écran
     */
    public void afficherFicheMedia(Media m) {
        vueDetail.afficherMedia(m);
        cardLayout.show(panelContenu, "DETAIL");
    }

    /**
     * Permet de revenir rapidement au catalogue principal.
     */
    public void retournerAuCatalogue() {
        cardLayout.show(panelContenu, "CATALOGUE");
    }
}