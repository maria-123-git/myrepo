package exception_example;

public class Normalclass {

	public static void main(String[] args) {
		//Arithmetic
		try
		{
		int a =20;
		int b =0;
		int c =a/b;
		System.out.println("The value of c is "+c);
		}
		catch(ArithmeticException ae)
		{
			System.out.println("Exception handled");
		}
		finally
		{
			System.out.println("Finally the block is printed");
		}
		
		//ArrayIndexOutofBound
		try
		{
		int a[] = {12,4,6,7};
		for(int i=0;i<=4;i++)
		{
			System.out.println(a[i]);
		}}
		catch(ArrayIndexOutOfBoundsException ex)
		{
			System.out.println("Exception is handled");
		}
		finally
		{
			System.out.println("The block is finally printed");
		}
		
		//NullPointer
		/*String s = null;
		System.out.println(s.length());*/

	}

}
