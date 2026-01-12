package interface_example;

public class Normalclass implements Interface1,Interface2{

	public static void main(String[] args) {
		Interface1 a1= new Normalclass();   //using reference creation of interface
		a1.show();
		a1.sum();
		Interface1.display();
		a1.print();
		Normalclass a2= new Normalclass(); // child class object creation
		a2.place();

	}

	@Override
	public void show() {
		int a=46;
		System.out.println("The value of a is "+a);
		
	}

	@Override
	public void sum() {
		int sum= a+b;
		System.out.println("The sum is "+sum);
		
	}

	@Override
	public void place() {
		System.out.println("The place is Muvattupuzha");
		
	}

}
