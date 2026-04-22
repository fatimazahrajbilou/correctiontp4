package Ex5;

public class Figure {
		protected double x;
	    protected double y;

	    public Figure(double x, double y) {
	        this.x = x;
	        this.y = y;
	    }
	 public void dessiner() {
	        System.out.println("Dessiner une figure .");
	    }

	    public void deplacer(int x, int y) {
	        System.out.println("Deplacer la figure vers (" + x + ", " + y + ")");
	    }
	    public void redimensionner(double facteur) {
	        System.out.println("Redimensionner la figure avec un facteur de " + facteur);
	    }

}
