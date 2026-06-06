package vues;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import cinebox.*;
import java.util.List;

public class VueUtilisateurs extends JPanel {
    private Utilisateur courant;
    private DefaultListModel<Utilisateur> modelAbos;
    private JList<Utilisateur> jListAbos;
    private JComboBox<Utilisateur> comboUsers;
    private JButton btnFollow;
    private DefaultListModel<ListeMedia> modelListes;
    private JList<ListeMedia> jListListes;

    public VueUtilisateurs(List<Utilisateur> users, Utilisateur courant) {
        this.courant = courant;
        setLayout(new BorderLayout(10, 10));
        setBackground(VuePrincipale.BACKGROUND);
        setBorder(new EmptyBorder(20, 20, 20, 20));

        // côté gauche :  abonnements 
        modelAbos = new DefaultListModel<>();
        for (Utilisateur u : courant.getAbonnements()) {modelAbos.addElement(u);}
        jListAbos = new JList<>(modelAbos);
        JScrollPane scrollAbos = new JScrollPane(jListAbos);
        JPanel left = new JPanel(new BorderLayout());
        left.add(new JLabel("Utilisateurs suivis"), BorderLayout.NORTH);
        left.add(scrollAbos, BorderLayout.CENTER);

        // droite : listes user sélectionné
        modelListes = new DefaultListModel<>();
        jListListes = new JList<>(modelListes);
        JPanel right = new JPanel(new BorderLayout());
        right.add(new JLabel("Listes de l'utilisateur"), BorderLayout.NORTH);
        right.add(new JScrollPane(jListListes), BorderLayout.CENTER);

        // barre dutilisateurs à suivre
        comboUsers = new JComboBox<>(users.toArray(new Utilisateur[0]));
        btnFollow = new JButton("Suivre");
        JPanel top = new JPanel(new FlowLayout());
        top.add(comboUsers);
        top.add(btnFollow);

        add(top, BorderLayout.NORTH);

        JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, left, right);
        split.setDividerLocation(300);
        add(split, BorderLayout.CENTER);

        //evenements, ecouteurs

        btnFollow.addActionListener(e -> {
            Utilisateur selected = (Utilisateur) comboUsers.getSelectedItem();

            if (selected != null) {courant.sAbonner(selected);
                refreshAbos(); }
        });

        jListAbos.addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                afficherListes(jListAbos.getSelectedValue());}});
        }

    private void refreshAbos() {
        modelAbos.clear();
        for (Utilisateur u : courant.getAbonnements()) {modelAbos.addElement(u);}}

    private void afficherListes(Utilisateur u) {modelListes.clear();
    if (u == null) return;
    for (ListeMedia l : u.getMesListes()) {modelListes.addElement(l);}}}