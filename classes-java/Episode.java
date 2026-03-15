public class Episode {

	private int nbSaison;
	private int nbEp;
	private String titreEp;
	private int dureeEp;

	public int getDureeEp() {
		return this.dureeEp;
	}

	/**
	 * 
	 * @param dureeEp
	 */
	public void setDureeEp(int dureeEp) {
		this.dureeEp = dureeEp;
	}

	public String getTitreEp() {
		return this.titreEp;
	}

	/**
	 * 
	 * @param titreEp
	 */
	public void setTitreEp(String titreEp) {
		this.titreEp = titreEp;
	}

	public int getNbEp() {
		return this.nbEp;
	}

	/**
	 * 
	 * @param nbEp
	 */
	public void setNbEp(int nbEp) {
		this.nbEp = nbEp;
	}

	public int getNbSaison() {
		return this.nbSaison;
	}

	/**
	 * 
	 * @param nbSaison
	 */
	public void setNbSaison(int nbSaison) {
		this.nbSaison = nbSaison;
	}

}