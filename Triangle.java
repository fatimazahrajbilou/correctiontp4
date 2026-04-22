package Ex5;

public class Triangle extends Figure{
	    private double a;
	    private double b;
	    private double c;
	    private double hauteur;

	    public Triangle(double x, double y, double a, double b, double c, double hauteur) {
	        super(x, y);
	        this.a = a;
	        this.b = b;
	        this.c = c;
	        this.hauteur = hauteur;
	    }

	    public void dessiner() {
	        System.out.println("Dessin un triangle au point (" + x + ", " + y + ").");
	    }

	    public void redimensionner(double facteur) {
	        if (facteur > 0) {
	            a =a* facteur;
	            b =b* facteur;
	            c =c* facteur;
	            hauteur =hauteur* facteur;
	        }
	    }

	    public double calculerPerimetre() {
	        return a + b + c;
	    }

	    public double calculerSurface() {
	        return (a * hauteur) / 2.0;
	    }
	}
