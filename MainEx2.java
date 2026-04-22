package Ex2;

public class Main {
		    public static void main(String[] args) {
		        Vehicule v = new Vehicule("Dacia");
		        v.afficherMarque();
		        v.demarrer();
		        v.arreter();

		        Voiture voiture = new Voiture("Renault", 4, "Essence");
		        voiture.afficherDetails();
		        voiture.demarrer();
		        voiture.klaxonner();
 }
}



