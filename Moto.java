package Ex9;

public class Moto extends Vehicule {
	
	private String typeMoto;

    public Moto(String typeMoto) {
        this.typeMoto = typeMoto;
    }

    public void demarrer() {
        System.out.println("La moto demarre .");
    }

    public void faireRoueArriere() {
        if (this.vitesse >= 20) {
            System.out.println("La moto fait une roue arriere !");
        } else {
            System.out.println("Vitesse insuffisante pour faire une roue arriere.");
        }
    }

    public void afficherTypeMoto() {
        System.out.println("Type de moto: " + typeMoto);
    }
	
	

}
