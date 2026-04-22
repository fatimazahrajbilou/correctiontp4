package Ex2;

public class Voiture extends Vehicule {
	protected int nombres_de_portes;
	protected String carburant;
	public Voiture(String marque,int nombres_de_portes,String carburant)
	{
		super(marque);
		this.nombres_de_portes=nombres_de_portes;
		this.carburant=carburant;
	}
	public void afficherDetails()
	{
		afficherMarque();
		System.out.println("Son nombre de portes est "+this.nombres_de_portes+" et le type de carbut est "+this.carburant);
	}
	public void klaxonner()
	{
		System.out.println("La voiture klaxonne -- Bip Bip !");
	}

}
