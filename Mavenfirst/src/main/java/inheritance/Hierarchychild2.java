package inheritance;

public class Hierarchychild2 extends Hierarchyparent{
	public void print()
	{
		System.out.println("Nice to meet you");
	}

	public static void main(String[] args) {
		Hierarchychild2 a2= new Hierarchychild2();
		a2.print();
		a2.show();

	}

}
