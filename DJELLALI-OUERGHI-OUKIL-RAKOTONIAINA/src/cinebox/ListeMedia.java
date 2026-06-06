package cinebox;

import java.util.ArrayList;
import java.util.List;
import java.io.Serializable;

public class ListeMedia implements Serializable{

    // Attributs
    private String nomListe;
    private boolean estDefaultListe; 
    private List<Media> contenu;     

    // Constructeur
    
    public ListeMedia(String nom, boolean estDefault) {
        this.nomListe = nom;
        this.estDefaultListe = estDefault;
        
        //initialisation de la liste
        this.contenu = new ArrayList<>();
    }

    // methode ajouter media
    
    public void ajouterMedia(Media m) {
        if (m != null && !this.contenu.contains(m)) {
            this.contenu.add(m);
        }
    }

    // methode supprimer media
   
    public void supprimerMedia(Media m) {
        this.contenu.remove(m);
    }

    //renomme la liste sauf celle par défaut
    
    public void renommerListe(String nouveauNom) {
        if (!this.estDefaultListe) {
            this.nomListe = nouveauNom;
        } else {
            System.out.println("Impossible de renommer la liste par défaut.");
        }
    }

    //----getters

    public String getNomListe() {
        return nomListe;
    }

    public List<Media> getContenu() {
        return contenu;
    }

    public boolean isDefault() {
        return estDefaultListe;
    }

    //Methode toString()  
    
    public String toString() {
        return "Liste [" + nomListe + "] contient " + contenu.size() + " médias.";
    }
}