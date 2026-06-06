package vues;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import cinebox.*;

public class VueListes extends JPanel {
	

    private Utilisateur utilisateurCourant;
    private JList<ListeMedia> jListListes;
    private DefaultListModel<ListeMedia> modelListes;
    private JList<Media> jListContenu;
    private DefaultListModel<Media> modelContenu;
    private JButton btnCreerListe;
    private JButton btnSupprimerMedia;
    private VuePrincipale parent;

    public VueListes(VuePrincipale parent, Utilisateur user) {
    this.parent = parent;
      this.utilisateurCourant = user;

        setLayout(new BorderLayout(10, 10));
        setBackground(VuePrincipale.BACKGROUND);
        setBorder(new EmptyBorder(20, 20, 20, 20));

        // pannel de gauche pour ttes les listes creees
        modelListes = new DefaultListModel<>();
        for (ListeMedia l : user.getMesListes()) {modelListes.addElement(l);}

        jListListes = new JList<>(modelListes);
        JScrollPane scrollListes = new JScrollPane(jListListes);

        JPanel leftPanel = new JPanel(new BorderLayout());
        leftPanel.add(new JLabel("Mes listes"), BorderLayout.NORTH);
        leftPanel.add(scrollListes, BorderLayout.CENTER);

        btnCreerListe = new JButton("Créer une liste");
        leftPanel.add(btnCreerListe, BorderLayout.SOUTH);

        // pannel de droite pour le contenu des listes ( a faire par soulaiman)
        modelContenu = new DefaultListModel<>();
       jListContenu = new JList<>(modelContenu);
        JScrollPane scrollContenu = new JScrollPane(jListContenu);

        btnSupprimerMedia = new JButton("Supprimer média");

        JPanel rightPanel = new JPanel(new BorderLayout());
        rightPanel.add(new JLabel("Contenu de la liste"), BorderLayout.NORTH);
        rightPanel.add(scrollContenu, BorderLayout.CENTER);
        rightPanel.add(btnSupprimerMedia, BorderLayout.SOUTH);

        
        JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, leftPanel, rightPanel);
        split.setDividerLocation(300);

        add(split, BorderLayout.CENTER);

        //EVENEMENTS (3 TYPES PARMI LES 4)

        // classe anonyme
        jListListes.addListSelectionListener(new javax.swing.event.ListSelectionListener() {
           
            public void valueChanged(javax.swing.event.ListSelectionEvent e) {
                if (!e.getValueIsAdjusting()) {
                    afficherContenuListe(jListListes.getSelectedValue());    } }
        });

        //  LAMBDA
        btnSupprimerMedia.addActionListener(e -> {
            ListeMedia liste = jListListes.getSelectedValue();
            Media m = jListContenu.getSelectedValue();

            if (liste != null && m != null) {
                liste.supprimerMedia(m);
                afficherContenuListe(liste); }
        });

       
        btnCreerListe.addActionListener(new EcouteurCreationListe()); }

    // classe imbriquee
    private class EcouteurCreationListe implements java.awt.event.ActionListener {
 public void actionPerformed(java.awt.event.ActionEvent e) {
            new VueCreationListe(VueListes.this, utilisateurCourant);}  }

    public void ajouterListe(ListeMedia liste) {
        modelListes.addElement(liste); }

    private void afficherContenuListe(ListeMedia liste) {
        modelContenu.clear();
        if (liste == null) return;

        for (Media m : liste.getContenu()) {
          modelContenu.addElement(m); }}
}