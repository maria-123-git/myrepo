package collectionexample;

import java.util.ArrayList;
import java.util.List;

public class List_example {

	public static void main(String[] args) {
		List<String>li=new ArrayList<String>();
		System.out.println(li);
		//add -to add the elements in collection
		li.add("Maria");
		li.add("How");
		li.add("are");
		li.add("you");
		li.add(null);
		li.add("Maria");
		System.out.println(li);
		
		//indexof() -To return the index of particular element,the first occurence of element
		System.out.println(li.indexOf("you"));
		System.out.println(li.indexOf("Maria"));
		
		//lastindexof() - To return the index of particular element,the last occurence of element
		System.out.println(li.lastIndexOf("Maria"));
		
		//remove() - To remove the particular object based on index
	    li.remove(4);
	    System.out.println(li);
	    
	    //get() - To get a particular element from a list
	    System.out.println(li.get(0));
	    
	    //contains()-To check whether the element is present or not in the list.It returns true when the element id found
	    System.out.println(li.contains("How"));
	    
	    //size()-To find the length of the list
	    System.out.println(li.size());
	    
	    //isempty()-To check whether the list is empty or not
	    if(li.isEmpty())
	    {
	    System.out.println("The list is empty");
	    }
	    else
	    {
	    	System.out.println("The list is not empty");
	    }
	    // for loop
	    for (int i=0;i<li.size();i++) {
	    	System.out.println(li.get(i));
	    }
	    // for each loop
	    for(String s1:li)
	    {
	    	System.out.println(s1);
	    }
	    
	    

	}

}
