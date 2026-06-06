package vues;

import javax.swing.*;
import java.awt.*;
import cinebox.*;

public class VueCreationListe extends JDialog {
    private JTextField tfNom;
    private JButton btnCreer;

    public VueCreationListe(VueListes parent, Utilisateur user) {
        setTitle("créer une liste");
        setSize(300, 150);
        setLocationRelativeTo(null);
        setModal(true);
        setLayout(new BorderLayout(10, 10));

        tfNom = new JTextField();
        btnCreer = new JButton("Créer");
        add(new JLabel("Nom de la liste :"), BorderLayout.NORTH);
        add(tfNom, BorderLayout.CENTER);
        add(btnCreer, BorderLayout.SOUTH);

        btnCreer.addActionListener(e -> {
            String nom = tfNom.getText().trim();
            if (!nom.isEmpty()) {ListeMedia nouvelle = new ListeMedia(nom, false);
                user.getMesListes().add(nouvelle);
               parent.ajouterListe(nouvelle);
                dispose();}
            });
            setVisible(true);}
}