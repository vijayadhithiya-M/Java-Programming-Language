package java_Example;

public class AgeInputException extends RuntimeException {
	
	AgeInputException(String msg) // default constructor
	{
		super(msg);
	}

}


public class Sample {
	int age;
	
	Sample(int age)
	{
		this.age = age;
	}
	void checkAge() throws AgeInputException
	{
		if(age>=18) // 15>=18
		{
			System.out.println("Valid Age");
		}
		else
		{
			throw new AgeInputException("Age is Not Valid Exception"); // To AgeinputException constructor
		}
	}

	public static void main(String[] args) {
		
		Sample Ex = new Sample(15);
		Ex.checkAge();

	}

}

