package aggregation;

public class Child {
	String address;
	int dob;
	Parent ref;
     public Child(String address,int dob,Parent ref)
     {
    	 this.address=address;
    	 this.dob=dob;
    	 this.ref=ref;
     }
     
     public void display()
     {
    	 System.out.println("The address of child is "+address +" and"+" dob is "+dob);
    	 System.out.println("The name is "+ref.name +" and "+"age is "+ref.age);
     }
	public static void main(String[] args) {
		Parent a2 = new Parent("Maria",28);
		Child a1= new Child("address1",1211,a2);//here a2 stores the values  and 28 as reference
		a1.display();

	}

}
