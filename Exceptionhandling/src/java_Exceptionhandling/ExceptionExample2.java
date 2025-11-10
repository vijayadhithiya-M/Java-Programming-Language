package java_Exceptionhandling;

public class ExceptionExample2 {

	public static void main(String[] args) {
		
		int[] a = {45,34,23,86,3,64}; // a[0]=45,a[1]=34,a[2]=23,a[3]=86,a[4]=3,a[5]=64
		try
		{
			System.out.println(a[6]);
		}
		catch(Exception e)
		{
		System.out.println("Index value issue");	
		}
		System.out.println("hi");
	}

}
