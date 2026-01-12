package stringprogram;

public class SwapWithoutTemporaryVariable {

	public static void main(String[] args) {
		int a =10;
		int b=5;
		System.out.println("Before swapping the values of a and b are a="+a +"\t"+ "b="+b);
		a = a+b;
		b = a-b;
		a = a-b;
		System.out.println("After swapping the values of a and b are a="+a +"\t"+"b="+b);
		
	}

}
