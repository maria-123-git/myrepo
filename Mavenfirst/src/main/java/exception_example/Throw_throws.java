package exception_example;

public class Throw_throws {

	public static void main(String[] args)throws Exception {
		int age =18;
		if(age>18)
		{
			System.out.println("Eligible for voting");
		}
		else
		{
			throw new Exception("Not eligible for voting");
		}
	}

}
