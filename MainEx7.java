package Ex7;

public class Main {

	public static void main(String[] args) {
		   Rectangle rectangle = new Rectangle(8, 4);
	        Cercle cercle = new Cercle(3);

	        rectangle.afficherDescription();
	        System.out.println("Surface rectangle: " + rectangle.calculerSurface());
	        System.out.println("Périmètre rectangle: " + rectangle.calculerPerimetre());

	        System.out.println();

	        cercle.afficherDescription();
	        System.out.println("Surface cercle: " + cercle.calculerSurface());
	        System.out.println("Périmètre cercle: " + cercle.calculerPerimetre());

	        System.out.println();
	        rectangle.comparerSurface(cercle);

	}

}
