package Ex9;

public class Main {

	public static void main(String[] args) {
		 VoitureElectrique ve = new VoitureElectrique(80, 250);
	        ve.demarrer();
	        ve.verifierBatterie();
	        ve.afficherAutonomie();
	        ve.optimiserConsommation();
	        ve.charger();
	        ve.verifierBatterie();

	        System.out.println("-----");

	        Moto moto = new Moto("Sportive");
	        moto.demarrer();
	        moto.accelerer(30);
	        moto.faireRoueArriere();
	        moto.freiner(10);
	        moto.afficherTypeMoto();

	}

}
