package polymorphismoverloading;

public class Child extends Parent{
	public void show(int a,int b)
	{
		int diff = a-b;
		System.out.println("The difference is "+diff);
		super.show(40, 12);
	}

	@Override
	public int product(int a, int b) {
		int product = a*b;
		System.out.println("The product is "+product);
		return super.product(12, 12);
	}
	
	

	@Override
	public void division(int a, int b) {
	    int quotient = a/b;
	    System.out.println("The quotient is "+quotient);
		super.division(30, 10);
	}

	public static void main(String[] args) {
		Child a1 = new Child();
		a1.show(20, 12);
		System.out.println("The product is "+a1.product(12, 30));
		a1.division(10, 5);
	}

}
