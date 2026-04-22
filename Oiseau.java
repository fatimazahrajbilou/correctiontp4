package Ex8;

public class Oiseau implements Volant{
    public void voler() {
        System.out.println("L\'oiseau s\'envol.");
    }
    public void atterrir() {
        System.out.println("L\'oiseau atterrit .");
    }

    public void changerAltitude(int altitude) {
        System.out.println("L\'oiseau vole a " + altitude + " metres.");
    }

    public void migrer() {
        System.out.println("L'oiseau migre vers une autre region.");
    }

    public void construireNid() {
        System.out.println("L\'oiseau construit son nid.");
    }
}
