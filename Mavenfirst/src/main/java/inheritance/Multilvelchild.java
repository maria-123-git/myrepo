package inheritance;

public class Multilvelchild extends Multilevelintermediate{
	public void product()
	{
		int a= 12;
		int b=10;
		int product= a*b;
		System.out.println("The sum is"+product);
	}

	public static void main(String[] args) {
		Multilvelchild a1= new Multilvelchild();
		a1.sum();
		a1.difference();
		a1.product();

	}

}
