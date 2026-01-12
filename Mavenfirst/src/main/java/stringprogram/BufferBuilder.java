package stringprogram;

public class BufferBuilder {

	public static void main(String[] args) {
		StringBuffer a1 = new StringBuffer("hello world");
		System.out.println(a1);
		StringBuilder a2 = new StringBuilder("hi");
		System.out.println(a2);
		//insert()- To insert a new string based on index position
		a1.insert(6, "nice ");
		System.out.println(a1);
		//append()-To add the string at last 
		a1.append(" thanks");
		System.out.println(a1);
		//replace()- To replace a starting based on index position
		a1.replace(6, 10, "beautiful");//starting and ending position
		System.out.println(a1);
		//reverse()-To reverse a string
		a2.reverse();
		a1.reverse();
		System.out.println(a2);
		System.out.println(a1);
		//delete()-To delete the string based on index position
		a1.reverse();
		a1.delete(22, 28);// starting and ending position
		System.out.println(a1);
	}

}
