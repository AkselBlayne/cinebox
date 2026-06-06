package main;

import factory.FactoryMedia;
import vues.VuePrincipale;

public class ApplicationMedias {
	public static void main(String[] args) {
		FactoryMedia.initDonnees();
		VuePrincipale vue = new VuePrincipale();
		vue.setVisible(true);
	}
}
