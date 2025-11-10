package Examples;

public class Employee {

	static int eid = 100; // static variable
	static String ename ="vijay";  // static variable
	
	static void display() // static Method
	{
		System.out.println("Employee ID " + eid);
		System.out.println("Employee Name " + ename);
	}
	
	public static void main(String args[])
	{
		display();
	}
	
}
