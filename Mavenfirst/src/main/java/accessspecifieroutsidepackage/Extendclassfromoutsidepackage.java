package accessspecifieroutsidepackage;

import accessspecifier.Extendclass;

public class Extendclassfromoutsidepackage extends Extendclass{

	public static void main(String[] args) {
		Extendclassfromoutsidepackage a1= new Extendclassfromoutsidepackage();
		a1.pubshow();
		a1.show();
		Extendclass a2 = new Extendclass();
		a2.pubshow();
        // here default method cannot be accessible since it is outside package
		// here private method cannot be accessible since it is outside class
	}

}
