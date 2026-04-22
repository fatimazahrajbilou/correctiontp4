package Ex3;

public class Main {

	public static void main(String[] args) {
		Compte courant = new CompteCourant(1000, 300);
        courant.afficher();
        courant.Retirer(1200);
        courant.afficher();

        System.out.println();

        CompteEpargne epargne = new CompteEpargne(5000, 0.05);
        epargne.afficher();
        epargne.ajouterInterets();
        epargne.afficher();


	}

}
