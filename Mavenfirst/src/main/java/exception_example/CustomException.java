package exception_example;

public class CustomException {

	public static void main(String[] args) throws MyException {
		int age =18;
		if(age>18)
		{
			System.out.println("Eligible for voting");
		}
		else
		{
			throw new MyException("Not eligible for voting");
		}

	}

}
