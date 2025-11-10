package DecisionMaking;

import java.util.Scanner;

public class Nested_IF_Example {

	public static void main(String[] args) {
		int age;
		String degree;
		int experience;
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Candidate Age");
		age = sc.nextInt();  // 24
		if(age>=18 && age<=45) // 24>=18 ( True ) && 24<=45 ( True )
		{
			System.out.println("Enter Candidate Degree");
			degree = sc.next(); // mca
			if(degree.equals("bca") || degree.equals("mca") || degree.equals("bcom"))
			{
				System.out.println("Enter Candidate Experience");
				experience = sc.nextInt();
				if(experience>=1 && experience<=5)
				{
					System.out.println("Dear Candidate, You're shortlisted for the interview");
				}
				else
				{
					System.out.println("Sorry !!, you're experience is not valid");
				}
			}
			else
			{
				System.out.println("Sorry !!, You're Degree is not valid");
			}
		}
		else
		{
			System.out.println("Sorry !! Your Age is not valid");
		}
		sc.close();

	}

}
