package vues;

import cinebox.Utilisateur;
import factory.FactoryMedia;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import cinebox.Media;
import java.awt.CardLayout;

/**
 * Fenêtre principale avec barre de navigation bordeaux 
 * author{Oukil Celia}
 */
public class VuePrincipale extends JFrame {

    private Utilisateur utilisateurCourant;
    private VueListes vueListes;
    private VueUtilisateurs vueUtilisateurs;

    public static final Color ROSE = new Color(161, 43, 66); // #A12B42 rose bordeaux
    public static final Color BACKGROUND = new Color(248, 245, 247); // #F8F5F7 fond clair

    private CardLayout cardLayout;
    private JPanel panelContenu; // Zone dynamique qui affiche les écrans

    // Vues enfants
    private VueCatalogueMedia vueCatalogue;
    private VueDetailMedia vueDetail;

    public VuePrincipale() {

        // ⚠️ IMPORTANT : initialisation des données
        FactoryMedia.initDonnees();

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

        // Logo Cinebox
        JLabel lblLogo;
        ImageIcon logoIcon = new ImageIcon("./images/cinebox-logo.png");      
        Image imageScaled = logoIcon.getImage().getScaledInstance(130, 40, Image.SCALE_SMOOTH);        
        lblLogo = new JLabel(new ImageIcon(imageScaled));    
        navbar.add(lblLogo, BorderLayout.WEST);

        // Navigation
        JPanel menuPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 5));
        menuPanel.setOpaque(false);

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
        add(navbar, BorderLayout.NORTH);

        // --- CardLayout
        cardLayout = new CardLayout();
        panelContenu = new JPanel(cardLayout);
        panelContenu.setBackground(BACKGROUND);

        // Utilisateur courant
        utilisateurCourant = FactoryMedia.getTousLesUtilisateurs().get(0);

        // Vues
        vueCatalogue = new VueCatalogueMedia(this);
        vueDetail = new VueDetailMedia(this);

        vueListes = new VueListes(this, utilisateurCourant);
        vueUtilisateurs = new VueUtilisateurs(FactoryMedia.getTousLesUtilisateurs(), utilisateurCourant);

        // ===== AJOUT AU CARDLAYOUT =====
        panelContenu.add(vueCatalogue, "CATALOGUE");
        panelContenu.add(vueDetail, "DETAIL");
        panelContenu.add(vueListes, "LISTES");
        panelContenu.add(vueUtilisateurs, "SOCIAL");

        panelContenu.add(creerEcranPlaceholder("Accueil - Bienvenue sur CineBox !"), "ACCUEIL");
        panelContenu.add(creerEcranPlaceholder("Mon Profil"), "PROFIL");

        add(panelContenu, BorderLayout.CENTER);

        // Navigation
        btnAccueil.addActionListener(e -> cardLayout.show(panelContenu, "ACCUEIL"));

        btnCatalogue.addActionListener(e -> {
            vueCatalogue.chargerCartesMedias();
            cardLayout.show(panelContenu, "CATALOGUE");
        });

        btnListes.addActionListener(e -> cardLayout.show(panelContenu, "LISTES"));
        btnSocial.addActionListener(e -> cardLayout.show(panelContenu, "SOCIAL"));
        btnProfil.addActionListener(e -> cardLayout.show(panelContenu, "PROFIL"));

        cardLayout.show(panelContenu, "ACCUEIL");
    }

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

    private JPanel creerEcranPlaceholder(String titre) {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(BACKGROUND);
        JLabel label = new JLabel(titre);
        label.setFont(new Font("Arial", Font.BOLD, 18));
        label.setForeground(new Color(100, 100, 100));
        panel.add(label);
        return panel;
    }

    public void afficherFicheMedia(Media m) {
        vueDetail.afficherMedia(m);
        cardLayout.show(panelContenu, "DETAIL");
    }

    public void retournerAuCatalogue() {
        cardLayout.show(panelContenu, "CATALOGUE");
    }
}