package vues;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import cinebox.Media;
import cinebox.Film;
import cinebox.Serie;
import factory.FactoryMedia;

/**
 * Grille d'affiches de films avec barre de recherche 
 * @author Oukil Celia
 */
public class VueCatalogueMedia extends JPanel {

    private JTextField tfRecherche;
    private JComboBox<String> comboType;
    private JPanel panelGrille;
    private VuePrincipale parent;

    public VueCatalogueMedia(VuePrincipale parentFrame) {
        this.parent = parentFrame;

        setLayout(new BorderLayout(20, 20));
        setBackground(VuePrincipale.BACKGROUND);
        setBorder(new EmptyBorder(25, 25, 25, 25));

        // --- 1.Recherche
        JPanel panelNord = new JPanel(new BorderLayout());
        panelNord.setOpaque(false);

        JLabel lblTitre = new JLabel("Catalogue de Médias");
        lblTitre.setFont(new Font("Arial", Font.BOLD, 24));
        lblTitre.setForeground(new Color(40, 40, 40));
        panelNord.add(lblTitre, BorderLayout.WEST);

        JPanel panelFiltres = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        panelFiltres.setOpaque(false);

        tfRecherche = new JTextField(" Rechercher un titre...", 22);
        tfRecherche.setFont(new Font("Arial", Font.PLAIN, 14));
        tfRecherche.setPreferredSize(new Dimension(200, 32));
        tfRecherche.setBorder(BorderFactory.createLineBorder(new Color(220, 210, 215), 1));

        String[] types = {"Tous les médias", "Films", "Séries"};
        comboType = new JComboBox<>(types);
        comboType.setFont(new Font("Arial", Font.PLAIN, 13));
        comboType.setPreferredSize(new Dimension(130, 32));

        panelFiltres.add(tfRecherche);
        panelFiltres.add(comboType);
        panelNord.add(panelFiltres, BorderLayout.EAST);

        add(panelNord, BorderLayout.NORTH);

        // --- 2. Grille de cartes
        panelGrille = new JPanel(new GridLayout(0, 4, 25, 25));
        panelGrille.setBackground(VuePrincipale.BACKGROUND);

        JScrollPane scrollPane = new JScrollPane(panelGrille);
        scrollPane.setBorder(null);
        scrollPane.setOpaque(false);
        scrollPane.getViewport().setOpaque(false);

        add(scrollPane, BorderLayout.CENTER);

        chargerCartesMedias();
    }

    /**
     * Parcourt la factory pour afficher les médias existants.
     */
    public void chargerCartesMedias() {
        panelGrille.removeAll();

        for (Media m : FactoryMedia.getTousLesMedias()) {
            JPanel card = creerCarteMedia(m);
            panelGrille.add(card);
        }

        panelGrille.revalidate();
        panelGrille.repaint();
    }

    /**
     * Crée une carte graphique pour un média donné (Affiche + Titre + Note/Type).
     */
    private JPanel creerCarteMedia(Media m) {
        JPanel card = new JPanel();
        card.setLayout(new BorderLayout(5, 5));
        card.setBackground(Color.WHITE); // Cartes blanches 
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(230, 220, 225), 1),
            BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));
        card.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        int w = 250;
        int h = 400;

        // Paramètres de l'affiche
        JLabel lblImg = new JLabel();
        lblImg.setPreferredSize(new Dimension(w, h));
        lblImg.setHorizontalAlignment(SwingConstants.CENTER);
        lblImg.setFont(new Font("Arial", Font.BOLD, 14));

        // Tente de charger le fichier d'image [6]
        ImageIcon imageAffiche = chargerAfficheMedia(m.getTitre(), w, h);

        if (imageAffiche != null) {
            // Si l'image est trouvée dans /images/, on l'affiche et n'affiche pas le fond rose
            lblImg.setIcon(imageAffiche);
            lblImg.setOpaque(false);
            lblImg.setText("");
        } else {
            // Si le fichier image est introuvable, dessin du fond rose
            lblImg.setOpaque(true);
            lblImg.setBackground(VuePrincipale.ROSE);
            lblImg.setForeground(Color.WHITE);
            lblImg.setText("<html><center><b>" + m.getTitre() + "</b></center></html>");
        }

        // Infos du film sous l'affiche
        JPanel textPanel = new JPanel(new GridLayout(2, 1, 2, 2));
        textPanel.setOpaque(false);

        JLabel lblTitle = new JLabel(m.getTitre());
        lblTitle.setFont(new Font("Arial", Font.BOLD, 14));
        lblTitle.setForeground(new Color(50, 50, 50));
        lblTitle.setHorizontalAlignment(SwingConstants.CENTER);

        String typeLabel = (m instanceof Film) ? "Film" : "Série";
        JLabel lblDetailMedia = new JLabel(String.format("★ %.1f  |  %s", m.getNoteMoyenne(), typeLabel));
        lblDetailMedia.setFont(new Font("Arial", Font.PLAIN, 12));
        lblDetailMedia.setForeground(new Color(130, 120, 125));
        lblDetailMedia.setHorizontalAlignment(SwingConstants.CENTER);

        textPanel.add(lblTitle);
        textPanel.add(lblDetailMedia);

        card.add(lblImg, BorderLayout.CENTER);
        card.add(textPanel, BorderLayout.SOUTH);

        // Interaction Clic
        card.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                parent.afficherFicheMedia(m);
            }
        });

        return card;
    }

    /**
     * Tente de charger et de redimensionner proprement le fichier d'image.
     */
    private ImageIcon chargerAfficheMedia(String titre, int largeur, int hauteur) {
        // Formate le titre pour correspondre au nom de fichier standard (ex: "Inception" -> "inception.jpg")
        String nomFichier = titre.toLowerCase()
                                 .replace(" ", "_")
                                 .replaceAll("[^a-z0-9_]", "") + ".jpg";

        // Tente de récupérer la ressource du package images
        java.net.URL imgURL = getClass().getResource("/images/" + nomFichier);

        if (imgURL != null) {
            ImageIcon icon = new ImageIcon(imgURL);
            // Redimensionne l'image aux dimensions de la carte en conservant un rendu net
            Image imageRedimensionnee = icon.getImage().getScaledInstance(largeur, hauteur, Image.SCALE_SMOOTH);
            return new ImageIcon(imageRedimensionnee);
        }
        
        return null; // Retourne null si aucune image n'est trouvée
    }
}