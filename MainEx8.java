package Ex8;

public class Main {

	public static void main(String[] args) {
		 	Volant v1 = new Avion();
	        Volant v2 = new Oiseau();

	        v1.voler();
	        v1.changerAltitude(10000);
	        v1.atterrir();

	        v2.voler();
	        v2.changerAltitude(50);
	        v2.atterrir();

	        System.out.println("-----");
	        
	        Avion avion = new Avion();
	        avion.embarquerPassagers();
	        avion.afficherAltitude(12000);

	        Oiseau oiseau = new Oiseau();
	        oiseau.migrer();
	        oiseau.construireNid();

	}

}
