package persistance;
import java.io.*;


public class GestionnairePersistance {
	public static void sauvegarder(Object objet) {
		try {
			FileOutputStream fichier = new FileOutputStream("cinebox.dat");
			ObjectOutputStream sortie = new ObjectOutputStream(fichier);
			sortie.writeObject(objet);
			sortie.close();
			System.out.println("Sauvegarde réussie");
		} catch (Exception e) {
			System.out.println("Erreur lors de la sauvegarde");
		}
	}
		public static  Object charger() {
			try {
				FileInputStream fichier = new FileInputStream("cinebox");
				ObjectInputStream entree = new ObjectInputStream(fichier);
				Object objet = entree.readObject();
				entree.close();
				System.out.println("Chargement réussi");
				return objet;
			} catch (Exception e) {
				System.out.println("Aucune sauvegarde trouvée");
				return null;
			}
	}

}
