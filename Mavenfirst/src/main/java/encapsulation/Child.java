package encapsulation;

public class Child {

	public static void main(String[] args) {
		Parent a1= new Parent();
		a1.setAge(28);
		System.out.println("The age is "+a1.getAge());
		a1.setName("Maria");
		System.out.println("My name is "+a1.getName());

	}

}
