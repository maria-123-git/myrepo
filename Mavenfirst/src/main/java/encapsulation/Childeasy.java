package encapsulation;

public class Childeasy {

	public static void main(String[] args) {
		Parenteasy a1= new Parenteasy();
		a1.setPlace("Muvattupuzha");
		a1.setPincode(1234);
		System.out.println("The place is "+a1.getPlace());
		System.out.println("The pin code is "+a1.getPincode());

	}

}
