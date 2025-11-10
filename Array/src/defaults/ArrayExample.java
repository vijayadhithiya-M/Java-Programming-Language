package defaults;
import java.util.Arrays;

public class ArrayExample {

	public static void main(String[] args) {
		
		// Direct variable value Initializing
		int[] a = {56,34,12,76,33,75,342,87,33,121,65};
		// To find array length
		int n = a.length; 
		System.out.println("Array Size - " + n);
		for(int i=0;i<n;i++) // For loop 
		{
			System.out.print(a[i]+" ");
		}
		// For Sorting Array [Build -in class ] - Arrays
		Arrays.sort(a);
		System.out.println("\nAfter Sorting Ascending Order");
		for(int i=0;i<n;i++) // For loop 
		{
			System.out.print(a[i]+" ");
		}
		System.out.println("\nAfter Sorting Descending Order");
		// Sathish Kumar Code
		for(int i=n-1;i>=0;i--) {
			System.out.print(a[i]+" ");
		}
		// Mohammed Riswan Code
		//Arrays.sort(a, Collections.reverseOrder());
	}

}
