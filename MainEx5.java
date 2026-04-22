package Ex5;

public class Main {

	public static void main(String[] args) {
		Cercle c = new Cercle(0, 0, 5);
        Triangle t = new Triangle(0, 0, 3, 4, 5, 4);

        c.dessiner();
        System.out.println("Surface du cercle: " + c.calculerSurface());
        System.out.println("Perimetre du cercle: " + c.calculerPerimetre());

        t.dessiner();
        System.out.println("Surface du triangle: " + t.calculerSurface());
        System.out.println("Perimetre du triangle: " + t.calculerPerimetre());
	}

}
