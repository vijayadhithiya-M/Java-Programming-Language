package DecisionMaking;

import java.util.Scanner;

public class IFELSE_Example {

	public static void main(String[] args) {
		
		int age; // int ( datatype ) , age (Variable name) 
		System.out.println("Enter Candidate Age");
		Scanner din = new Scanner(System.in);
		age = din.nextInt();  // 17
		if(age>=18 && age<=45) // 17>=18
		{
			System.out.println("Candidate is valid");
		}
		else
		{
			System.out.println("Candidate is Invalid");
		}
		din.close();
	}

}
