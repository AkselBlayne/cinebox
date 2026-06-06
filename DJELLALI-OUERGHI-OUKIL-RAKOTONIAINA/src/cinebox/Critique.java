package cinebox;
import java.io.Serializable;
public class Critique implements Serializable {

    // attributs
    private String commentaire;
    private int nbEtoiles; // Doit être entre 1 et 5
    private Utilisateur auteur;
    private Media media;

    //constructeur
    
    public Critique(int nbEtoiles, String commentaire, Utilisateur auteur, Media media) {
        this.nbEtoiles = nbEtoiles;
        this.commentaire = commentaire;
        this.auteur = auteur;
        this.media = media;
    }

    // methodes
    public void editCommentaire(String texte) {
        if (texte != null && !texte.isEmpty()) {
            this.commentaire = texte;
        }
    }

    //getters & setters

    public String getCommentaire() { return commentaire; }
    public void setCommentaire(String commentaire) { this.commentaire = commentaire; }

    public int getNbEtoiles() { return nbEtoiles; }
    public void setNbEtoiles(int nbEtoiles) { 
        if (nbEtoiles >= 1 && nbEtoiles <= 5) {
            this.nbEtoiles = nbEtoiles; 
        }
    }

    public Utilisateur getAuteur() { return auteur; }
    public void setAuteur(Utilisateur auteur) { this.auteur = auteur; }

    public Media getMedia() { return media; }
    public void setMedia(Media media) { this.media = media; }

    // methode toString()
   
    public String toString() {
        return auteur.getPseudo() + " a noté " + media.getTitre() + " : " + nbEtoiles + "★";
    }
}