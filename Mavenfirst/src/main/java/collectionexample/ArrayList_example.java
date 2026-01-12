package collectionexample;

import java.util.ArrayList;
import java.util.Iterator;

public class ArrayList_example {

	public static void main(String[] args) {
		ArrayList<String> ar=new ArrayList<String>();
		ar.add("Hello");
		ar.add("world");
		ar.add(null);
		ar.add("thank you");
		System.out.println(ar);
		ArrayList<String> ar1=new ArrayList<String>();
		ar1.add("Nice");
		ar1.add("meet to you");
		ar1.add(null);
		System.out.println(ar1);
		
		//addAll()-To add two lists
		System.out.println(ar.addAll(ar1));
		System.out.println(ar);
		
		//containsAll()-To check whether a list is present in another list
		System.out.println(ar.containsAll(ar1));
	    System.out.println(ar);
	    System.out.println(ar1.containsAll(ar));
	    
	    //Iteration
	    Iterator<String> it = ar.iterator();
	    while(it.hasNext()) //To check whether the elements present or not
	    {
	    	System.out.println(it.next()); //To print the elements
	    }
	    it.remove(); //remove last element
	    System.out.println(ar);

	}

}
