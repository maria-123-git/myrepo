package inheritance;

public class Child extends Singleparent {
	public void display()
	{
		int number=80;
		System.out.println(number);
	}

	public static void main(String[] args) {
		
		Child a1 = new Child();
		a1.display();
		a1.show();
		Singleparent a2 = new Singleparent();
		a2.show();

	}

}
