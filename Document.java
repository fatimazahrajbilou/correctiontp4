package Ex10;

public abstract class Document {
		protected int identifiant;
	    protected String titre;
	    protected String auteur;
	    protected boolean disponible;
	    protected int nombreEmprunts=0;

	    public Document(int identifiant, String titre, String auteur) {
	        this.identifiant = identifiant;
	        this.titre = titre;
	        this.auteur = auteur;
	        this.disponible = true;
	    }

	    public void emprunter() {
	        if (disponible==true) {
	            disponible = false;
	            nombreEmprunts++;
	            System.out.println("Document emprunte: " + titre);
	        } else {
	            System.out.println("Document indisponible: " + titre);
	        }
	    }

	    public void retourner() {
	        disponible = true;
	        System.out.println("Document retourne: " + titre);
	    }

	    public void afficherInformations() {
	        System.out.println("ID: " + identifiant + ", Titre: " + titre + ", Auteur: " + auteur
	                + ", Disponible: " + (disponible ? "Oui" : "Non"));
	    }

	    public abstract int calculerDureeEmpruntMax();

}
