package interface_example;

public interface Interface1 {
	public abstract void show();
	public static final int a =78;
	int b=90;
    public abstract void sum();
    public static void display()
    {
    	System.out.println("Helloo");
    }
    default void print()
    {
    	System.out.println("Hiii");
    }
}
