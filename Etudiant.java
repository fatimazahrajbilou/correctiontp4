package Ex1;

public class Etudiant extends Personne {
	protected String niveau_etude;
	protected double moyenne;
	public Etudiant (String nom,String prenom,int age,String niveau_etude,double moyenne)
	{
		super(nom,prenom,age);
		this.niveau_etude=niveau_etude;
		this.moyenne=moyenne;
	}
	public String calculerMention()
	{
		if(this.moyenne<10)
			return "Ajourne !";
		else if(this.moyenne<12)
			return "Passable !";
		else if(this.moyenne<14)
			return "Assez bien !";
		else if(this.moyenne<16)
			return "Bien !";
		else
			return "Tres bien !";
	}
	public String estAdmis()
	{
		if(this.moyenne<10)
			return "non valide";
		return "valide";
	}
	public void afficherProfil()

	{
		super.sePresenter();
		System.out.println("Vous etes un(e) etudiant(e) en"+this.niveau_etude+",votre moyenne est "+this.moyenne+".Vous avez "+this.estAdmis()+" le module avec une mention "+this.calculerMention());	
}

}
