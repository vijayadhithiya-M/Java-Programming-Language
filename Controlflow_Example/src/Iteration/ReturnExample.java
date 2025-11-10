package Iteration;

import java.util.Scanner;

public class ReturnExample {

	public static void main(String[] args) {
		
		String[] student= {"Harish","Mahesh","Karthik","Ravi","Gopi","Shiva","Lokesh"};
		int n = student.length;
		int count=0;
		String search;
		Scanner din = new Scanner(System.in);
		System.out.println("Enter Student Name To Search");
		search = din.next();  // Gagan
		for(int i=0;i<n ; i++) // 0<7,1<7,2<7,3<7,4<7,5<7,6<7,7<7( false)
		{
			if(student[i].equals(search)) // Ravi.equals(Gagan)
			{
				count=1;
				break;
			}
		}
		if(count==0)
		{
			System.out.println("Student Record Not Found");
		}
		else
		{
			System.out.println("Student Record Found");
		}
		din.close();

	}

}

