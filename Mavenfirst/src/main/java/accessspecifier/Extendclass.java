package accessspecifier;

public class Extendclass extends Normalclass{

	public static void main(String[] args) {
		Extendclass a1= new Extendclass();
		a1.defshow();
		a1.pubshow();
		a1.show();
		// here private method cannot be accessible since it is outside class

	}

}
