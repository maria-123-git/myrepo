package accessspecifier;

public class Normalclass {
	public void pubshow()
	{
		System.out.println("This is a public method");
	}

	private void privateshow()
	{
		System.out.println("This is a private method");
	}
	
	void defshow()
	{
		System.out.println("This is a default method");
	}
	
	protected void show()
	{
		System.out.println("This is a protected method");
	}
	public static void main(String[] args) {
		Normalclass a1 = new Normalclass();
		a1.pubshow();
		a1.defshow();
		a1.privateshow();
		a1.show();

	}

}
