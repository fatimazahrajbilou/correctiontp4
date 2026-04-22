package Ex9;

public class VoitureElectrique extends Vehicule implements Electrique {
		private int batterie;
	    private int autonomie;

	    public VoitureElectrique(int batterie, int autonomie) {
	        this.batterie = batterie;
	        this.autonomie = autonomie;
	    }

	    public void demarrer() {
	            System.out.println("La voiture electrique demarre .");
	    }

	    public void charger() {
	       this.batterie = 100;
	        System.out.println("Voiture rechargee à 100%.");
	    }

	    public void verifierBatterie() {
	        System.out.println("Niveau de batterie: " +this. batterie + "%");
	    }

	    public void afficherAutonomie() {
	        System.out.println("Autonomie estimee: " + this.autonomie + " km");
	    }

	    public void optimiserConsommation() {
	        this.autonomie =this.autonomie+ 20;
	        System.out.println("Consommation optimisee. Nouvelle autonomie: " + autonomie + " km");
	    }
	}

