package Ex3;

public class CompteCourant extends Compte{
	protected double AutoriseDecouvert;
    public CompteCourant(double solde, double AutoriseDecouvert) 
    {
        super(solde);
        this.AutoriseDecouvert = AutoriseDecouvert;
    }
    public void autoriserDecouvert(double montant) {
        if (montant >= 0)
            this.AutoriseDecouvert = montant;
    }
    public double calculerFrais() {
        if (this.solde < 0) {
            return Math.abs(this.solde) * 0.02;
        }
        return 0.0;
    }
    public void afficher() {
        System.out.println("Compte courant de Solde: " + solde + " et de Decouvert autorise: " + AutoriseDecouvert);
    }

}
