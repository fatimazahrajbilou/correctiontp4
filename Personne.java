package Ex1;

public class Personne {
	protected String nom,prenom;
	protected int age;
	
	public Personne(String nom,String prenom,int age)
	{
		this.nom=nom;
		this.prenom=prenom;
		this.age=age;
	}
	
	public void afficherInformations()
	{
		System.out.println("Prenom :"+this.prenom+".Nom : "+this.nom+" .Age : "+this.age);
	}
	public boolean estMajeur()
	{
		if(this.age>=18)
			return true;
		return false;
	}
	public void sePresenter()
	{
		System.out.println("Votre nom complet est "+this.prenom+" "+this.nom+" et vous avez "+this.age+" ans");
	}
	
} 
