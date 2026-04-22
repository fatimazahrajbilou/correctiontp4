package Ex7;


public abstract class Forme {
    public abstract double calculerSurface();

    public void afficherDescription() 
    {
        System.out.println("Je suis une forme geometrique.");
    }

    public void comparerSurface(Forme f) {
        double s1 = this.calculerSurface();
        double s2 = f.calculerSurface();

        if (s1 > s2) {
            System.out.println("La surface de la forme courante est plus grande.");
        } else if (s1 < s2) {
            System.out.println("La surface de la forme passee en parametre est plus grande.");
        } else {
            System.out.println("Les deux formes ont la meme surface.");
        }
    }
}
