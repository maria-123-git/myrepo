package collectionexample;

import java.util.HashSet;
import java.util.Set;

public class Set_example {

	public static void main(String[] args) {
		Set<String> se = new HashSet<String>();
		
		//Set is unordered and does not allow multiple repetition
		//It does not allow methods based on index
		se.add("Hii");
		se.add(null);
		se.add("How are you");
		se.add(null);
		se.add("Hii");
		System.out.println(se);
		
		//clear()-To clear the elements
		se.clear();
		System.out.println(se);

	}

}
