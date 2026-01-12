package abstraction;

public abstract class Abstractclass {
	public abstract void show();
	public abstract int display(int b);
	public void print(int a,int b)
	{
		System.out.println("The value of a and b are "+a +"\t"+b );
	}
	
	public static int sum(int a,int b)
	{
		int sum=a+b;
		return sum;
	}
	
	/*public Abstractclass()
	{
		int t=30;
		System.out.println("The value of t is "+t);
	}*/
	
	public Abstractclass(int s)
	{
		System.out.println("The value of s is "+s);
	}
}
