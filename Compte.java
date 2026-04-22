package Ex3;

public class Compte {

		protected double solde;
		public Compte(double solde)
		{
			this.solde=solde;
		}
		public void Deposer(double montant)
		{
			this.solde=this.solde+montant;
			System.out.println("Votre depot est bien effectuee "+montant+" DH");
		}
		public void Retirer(double montant)
		{
			if (montant<=this.solde)
			{
				this.solde=this.solde-montant;
				System.out.println("Retrait effectue: " + montant);
			}
			else
				System.out.println("Solde insuffisant");
			
		}
		public double consulterSolde() 
		{
		    return solde;
		}

		 public void afficher() 
		 {
			System.out.println("Votre solde est "+this.solde);
		 }

}
