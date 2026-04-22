package Ex10;

public class Livre extends Document implements Empruntable {
    private int nombreDePages;
    private String genre;

    public Livre(int identifiant, String titre, String auteur, int nombreDePages, String genre) {
        super(identifiant, titre, auteur);
        this.nombreDePages = nombreDePages;
        this.genre = genre;
    }
    public int calculerDureeEmpruntMax() {
        return 21;
    }

    public void afficherDetails() {
        afficherInformations();
        System.out.println("son nombres de Pages: " + nombreDePages + ", son Genre: " + genre);
    }

    public void recommander() {
        System.out.println("Ce livre est  adapte a ceux qui aiment le genre " + genre );
    }
    public boolean estDisponible() {
        return disponible;
    }

    public void reserver() {
        if (disponible==false) {
            System.out.println("Le livre " + titre + " est disponible,il n’est pas necessaire de le reserver.");
        } else {
            System.out.println("Reservation enregistree pour le livre: " + titre);
        }
    }

}
