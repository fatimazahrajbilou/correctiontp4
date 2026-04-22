package Ex8;

public class Avion implements Volant {
	  public void voler() {
	        System.out.println("L\'avion decolle.");
	    }

	    public void atterrir() {
	        System.out.println("L\'avion atterrit sur la piste.");
	    }

	    public void changerAltitude(int altitude) {
	        System.out.println("L\'avion vole a " + altitude + " metres.");
	    }

	    public void embarquerPassagers() {
	        System.out.println("Les passagers embarquent dans l'avion.");
	    }

	    public void afficherAltitude(int altitude) {
	        System.out.println("Altitude actuelle: " + altitude + " metres.");
	    }

}
