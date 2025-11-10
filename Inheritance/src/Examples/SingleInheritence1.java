package Examples;
import java.util.Scanner;

class Employee1   // Base class 
{
	int empId;
	String empName,empEmail,empDesignation;
	public Employee1(int empId, String empName, String empEmail, String empDesignation) {
		this.empId = empId;
		this.empName = empName;
		this.empEmail = empEmail;
		this.empDesignation = empDesignation;
	}
	
}
class SalaryDetails1 extends Employee1 // Derived class
{
	double empSalary,empAllowance;
	double empTotalSalary;
	
	SalaryDetails1(int empId,String empName,String empEmail,String empDesignation,double empSalary)	// Constructor with argument
	{
		super(empId,empName,empEmail,empDesignation); // Method
		this.empSalary = empSalary;
	}
	void report()
	{
		if(empDesignation.equals("Manager"))
		{
			empAllowance = 0.18;
		}
		else if(empDesignation.equals("Sales"))
		{
			empAllowance = 0.16;
		}
		else if(empDesignation.equals("Developer"))
		{
			empAllowance = 0.13;
		}
		else if(empDesignation.equals("Executive"))
		{
			empAllowance = 0.21;
		}
		else
		{
			empAllowance = 0.09;
		}
		empTotalSalary = empSalary + (empSalary * empAllowance);
	}
	void display()
	{
		System.out.println("Employee Id - " + empId);
		System.out.println("Employee Name - " + empName);
		System.out.println("Employee Email - " + empEmail);
		System.out.println("Employee Designation - " + empDesignation);
		System.out.println("Employee Salary - " + empSalary);
		System.out.println("Employee Allowance - " + empAllowance);
		System.out.println("Employee Total Salary - " + empTotalSalary);
		System.out.println("********************************************");
	}
}

public class SingleInheritence1 {

	public static void main(String[] args) {
		
		// Array Of Objects
		int n;
		System.out.println("Enter Number of Employee Objects to Create");
		Scanner din = new Scanner(System.in);
		n = din.nextInt(); // 50
		SalaryDetails1[] SD = new SalaryDetails1[n];
		// SD[0],SD[1],SD[2],SD[3]........SD[99]
		// Static 6 Objects 
		//SD[0] = new SalaryDetails1(100,"Harish","Harish@gmail.com","Developer",32000);
		//SD[1] = new SalaryDetails1(101,"Lokesh","loki@gmail.com","Admin",12000);
		//SD[2] = new SalaryDetails1(102,"Jagan","jagge@gmail.com","Sales",32800);
		//SD[3] = new SalaryDetails1(103,"Mahesh","mahi@gmail.com","Sales",42000);
		//SD[4] = new SalaryDetails1(104,"Karthik","kar@gmail.com","Manager",52000);
		//SD[5] = new SalaryDetails1(105,"Farhan","far@gmail.com","Executive",42000);
		
		int eid;
		String ename,email,edesignation;
		double esalary;
		for(int i=0;i<n;i++) // 0<50,1<50,2>50
		{
			System.out.println("Enter Employee Id -");
			eid = din.nextInt();
			System.out.println("Enter Employee Name -");
			ename = din.next();
			System.out.println("Enter Employee Email -");
			email = din.next();
			System.out.println("Enter Employee Designation");
			edesignation = din.next();
			System.out.println("Enter Employee Salary");
			esalary = din.nextDouble();
			SD[i]= new SalaryDetails1(eid,ename,email,edesignation,esalary);
		}
		
		// Loop
		System.out.println(SD.length);
		for(int i=0;i<SD.length;i++)
		{
			SD[i].report();
			SD[i].display();
		}
		din.close();
	}

}
