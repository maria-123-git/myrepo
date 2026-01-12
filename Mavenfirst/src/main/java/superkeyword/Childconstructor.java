package superkeyword;

public class Childconstructor extends Parentconstructor{
	public Childconstructor()
	{
		super(12,13);
		System.out.println("how are you");
	}
	
	public Childconstructor(int a)
	{  //automatically invoke default constructor if nothing is called here
	    System.out.println("The value of a is "+a);	
	}

	public static void main(String[] args) {
		Childconstructor a1 = new Childconstructor();
		Childconstructor a2 = new Childconstructor(67);
	}

}
