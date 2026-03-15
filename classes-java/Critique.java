public class Critique {

	private String commentaire;
	private int nbEtoiles;

	public String getCommentaire() {
		return this.commentaire;
	}

	/**
	 * 
	 * @param commentaire
	 */
	public void setCommentaire(String commentaire) {
		this.commentaire = commentaire;
	}

	public Utilisateur getAuteur() {
		// TODO - implement Critique.getAuteur
		throw new UnsupportedOperationException();
	}

	/**
	 * 
	 * @param auteur
	 */
	public void setAuteur(Utilisateur auteur) {
		// TODO - implement Critique.setAuteur
		throw new UnsupportedOperationException();
	}

	public int getNbEtoiles() {
		return this.nbEtoiles;
	}

	/**
	 * 
	 * @param nbEtoiles
	 */
	public void setNbEtoiles(int nbEtoiles) {
		this.nbEtoiles = nbEtoiles;
	}

	/**
	 * 
	 * @param texte
	 */
	public void editCommentaire(String texte) {
		// TODO - implement Critique.editCommentaire
		throw new UnsupportedOperationException();
	}

}