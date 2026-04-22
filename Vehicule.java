package Ex9;

public abstract class Vehicule {
	  protected int vitesse;

	    public void accelerer(int valeur) {
	        vitesse =vitesse+ valeur;
	        System.out.println("Vitesse augmente a " + vitesse + " km/h.");
	    }

	    public void freiner(int valeur) {
	        vitesse =vitesse- valeur;
	        if (vitesse < 0)
	        	vitesse = 0;
	        System.out.println("Vitesse reduite a " + vitesse + " km/h.");
	    }

	    public abstract void demarrer();

}
