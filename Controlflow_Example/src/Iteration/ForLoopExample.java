package Iteration;

import java.util.Scanner;

public class ForLoopExample {

	public static void main(String[] args) {
		
		int i,j,n;
		Scanner din = new Scanner(System.in);
		System.out.println("Enter Nth Term");
		n = din.nextInt();
		for(i=0;i<=n;i++)
		{
			for(j=0;j<=n;j++)
			{
				System.out.print("* ");
			}
			System.out.println();
		}

	}

}

