package abstraction;

public class Normalclass extends Abstractclass{

	public static void main(String[] args) {
		Normalclass a1=new Normalclass();
		a1.show();
		System.out.println("The value of b is "+a1.display(89));
		a1.print(12, 70);
		System.out.println("The sum is "+Abstractclass.sum(34, 50));
		a1.value();
		
		//Abstract class reference method
		
		Abstractclass a2 = new Normalclass();
		a2.show();
		System.out.println("The value of b is "+a2.display(67));
		a2.print(28, 70);
		//a2.value(); we does not call child class property by creating parent class object

	}
	
	public Normalclass()
	{
		super(25);
	}
	
	public void value()
	{
		int d=45;
		System.out.println("The value of d is "+d);
	}

	@Override
	public void show() {
		int a=78;
		System.out.println("The value of a is "+a);
		
	}

	@Override
	public int display(int b) {
		return b;
	}

}
