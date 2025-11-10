package DecisionMaking;

import java.util.Scanner;

public class IFExample {
	public static void main(String[] args) {
		
		int age; // int ( datatype ) , age ( variable name )
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Candidate Age");
		age = sc.nextInt();
		if(age>=18 && age<=45) // 21>=18 [ TRUE ] AND 21<=45 [ TRUE ]
		{
			System.out.println("Candidate is eligible");
		}
        sc.close();
	}

}
