package Ex4;

public class Main {

	public static void main(String[] args) {
		
			Chien a1 = new Chien();
			Chat a2 = new Chat();
	        a1.crier();
	        a2.crier();
	        ((Chien) a1).garder();
	        ((Chat) a2).ronronner();

	}

}
