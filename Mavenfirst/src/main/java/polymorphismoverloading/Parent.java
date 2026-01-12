package polymorphismoverloading;

public class Parent {
	public void show(int a,int b)
	{
		int sum = a+b;
		System.out.println("The sum is "+sum);
	}
	
	public int product(int a,int b)
	{
		int product = a*b;
		return product;
	}
	
	public void division(int a,int b)
	{
		int quotient = a/b;
		System.out.println("The quotient is "+quotient);
	}

}
