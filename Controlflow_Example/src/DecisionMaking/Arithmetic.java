package DecisionMaking;

import java.util.Scanner;

public class Arithmetic {
	public static void main(String[] args) {
		int x,y,z;
		Scanner din = new Scanner(System.in);
		System.out.println("Enter X value");
		x = din.nextInt();
		System.out.println("Enter Y value");
		y = din.nextInt();
		String option;  // Integer
		System.out.println("1. For Addition\n2. For Subtraction\n3. For Multiplication\n4. For Division\n5. For Modulus");
		option = din.next(); // 1 or 2 or 3 or 4 or 5
		switch(option) // 1
		{
		case "add": z = x + y;
				System.out.println("Addition Result - " + z);
			break;
		case "sub": z = x - y;
				System.out.println("Substraction Result - " + z);
			break;
		case "mul": z = x * y;
				System.out.println("Multiplication Result - " + z);
			break;
		case "div": z = x / y;
				System.out.println("Division Result - " + z);
			break;
		case "mod": z = x % y;
				System.out.println("Modulus Result - " + z);
			break;
		default: System.out.println("Invalid Choice");
		}
		din.close();

	}

}



