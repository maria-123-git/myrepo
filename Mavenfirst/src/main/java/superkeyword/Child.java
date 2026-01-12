package superkeyword;

public class Child extends Parent {

	String colour = "red";
	
	public void display()
	{
		System.out.println(super.colour);
	}
	public static void main(String[] args) {
		Child a1 = new Child();
		System.out.println(a1.colour);
		a1.display();
		// TODO Auto-generated method stub
        
	}
}
