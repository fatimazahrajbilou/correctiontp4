package Ex3;

public class CompteEpargne extends Compte{
	 private double tauxInteret;

	    public CompteEpargne(double solde, double tauxInteret) {
	        super(solde);
	        this.tauxInteret = tauxInteret;
	    }

	    public double calculerInterets() {
	        return solde * tauxInteret;
	    }

	    public void ajouterInterets() {
	        double interets = calculerInterets();
	        solde =solde+ interets;
	        System.out.println("Interets ajoutes: " + interets);
	    }
	    public void afficher() {
	        System.out.println("Compte epargne de solde: " + solde + " et le Taux: " + (tauxInteret * 100) + "%");
	    }

}
