public class Utilisateur {

	private String pseudo;
	private String mail;
	private String photoProfil;
	private int nbFilmsVus;
	private int nbSeriesVues;

	public String getPseudo() {
		return this.pseudo;
	}

	/**
	 * 
	 * @param pseudo
	 */
	public void setPseudo(String pseudo) {
		this.pseudo = pseudo;
	}

	public String getMail() {
		return this.mail;
	}

	/**
	 * 
	 * @param mail
	 */
	public void setMail(String mail) {
		this.mail = mail;
	}

	public List<ListeMedia> getMesListes() {
		// TODO - implement Utilisateur.getMesListes
		throw new UnsupportedOperationException();
	}

	public List<Utilisateur> getAbonnements() {
		// TODO - implement Utilisateur.getAbonnements
		throw new UnsupportedOperationException();
	}

	public String getPhotoProfil() {
		return this.photoProfil;
	}

	/**
	 * 
	 * @param photoProfil
	 */
	public void setPhotoProfil(String photoProfil) {
		this.photoProfil = photoProfil;
	}

	public int getNbFilmsVus() {
		return this.nbFilmsVus;
	}

	/**
	 * 
	 * @param nbFilmsVus
	 */
	public void setNbFilmsVus(int nbFilmsVus) {
		this.nbFilmsVus = nbFilmsVus;
	}

	public int getNbSeriesVues() {
		return this.nbSeriesVues;
	}

	/**
	 * 
	 * @param nbSeriesVues
	 */
	public void setNbSeriesVues(int nbSeriesVues) {
		this.nbSeriesVues = nbSeriesVues;
	}

	/**
	 * 
	 * @param u
	 */
	public void sAbonner(Utilisateur u) {
		// TODO - implement Utilisateur.sAbonner
		throw new UnsupportedOperationException();
	}

	/**
	 * 
	 * @param u
	 */
	public void seDesabonner(Utilisateur u) {
		// TODO - implement Utilisateur.seDesabonner
		throw new UnsupportedOperationException();
	}

}