package java_Exceptionhandling;

import java.util.Scanner;

public class ExceptionProgram {
	int age;
	Scanner din = new Scanner(System.in);
	
	void kholi()
	{
		System.out.println("Enter Virat Kholi age - ");
		try
		{
			age = din.nextInt();
			System.out.println("Virat Kholi is playing - Age " + age);
		}
		catch(Exception e)
		{
			System.out.println("Please check your entered input");
			din.nextLine();
		}
	}
	void rohit()
	{
		System.out.println("Enter Rohit Sharma age - ");
		age = din.nextInt();
		System.out.println("Rohit Sharma is playing - Age " + age);
	}

	public static void main(String[] args) {
		
		ExceptionProgram Exp = new ExceptionProgram();
		Exp.kholi();
		Exp.rohit();

	}

}


