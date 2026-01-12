package superkeyword;

public class Childmethod extends Parentmethod{
	public void show()
	{
		super.display();
		System.out.println("nice to meet you");
		System.out.println(super.sum(17, 10));
		this.print();
	}
	
	public void print()
	{
		System.out.println("thank you");
	}

	public static void main(String[] args) {
		Childmethod a1 = new Childmethod();
		a1.show();
		a1.display();

	}

}
