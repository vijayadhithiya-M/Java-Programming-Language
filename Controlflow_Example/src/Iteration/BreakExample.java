package Iteration;

public class BreakExample {

	public static void main(String[] args) {
		
		for(int i=1;i<=10;i++) // 1<=10,2<=10,3<=10,4<=10,5<=10
		{
			if(i==5) // 5==5 True
			{
				break;
			}
			System.out.print(i+"\t"); // 1234
		}

	}

}
