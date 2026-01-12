package inheritance;

public class Hierarchychild1 extends Hierarchyparent{

	public void display()
	{
		System.out.println("Hi");
	}
	public static void main(String[] args) {
		Hierarchychild1 a1= new Hierarchychild1();
		a1.display();
		a1.show();

	}

}
