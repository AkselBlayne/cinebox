public class Critique {

	private String commentaire;
	private int nbEtoiles;
	private Utilisateur auteur;
	
	
	public String getCommentaire() {
		return this.commentaire;
	}

	public void setCommentaire(String commentaire) {
		this.commentaire = commentaire;
	}
	
	
	public Utilisateur getAuteur() {
		return this.auteur;
	}
	
	public void setAuteur(Utilisateur auteur) {
		this.auteur= auteur;
	}

	public int getNbEtoiles() {
		return this.nbEtoiles;
	}

	public void setNbEtoiles(int nbEtoiles) {
		if(nbEtoiles >=1 && nbEtoiles<=5) {
			this.nbEtoiles = nbEtoiles;
		}
	}
	
	public void editCommentaire(String texte) {
		this.commentaire=texte;
	}

}