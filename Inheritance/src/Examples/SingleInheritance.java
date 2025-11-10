package Examples;
class Employee   // Base class 
{
	int empId;
	String empName,empEmail,empDesignation;
	public Employee(int empId, String empName, String empEmail, String empDesignation) {
		this.empId = empId;
		this.empName = empName;
		this.empEmail = empEmail;
		this.empDesignation = empDesignation;
	}
	
}
class SalaryDetails extends Employee // Derived class
{
	double empSalary,empAllowance;
	double empTotalSalary;
	
	SalaryDetails(int empId,String empName,String empEmail,String empDesignation,double empSalary)	// Constructor with argument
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
	}
}

public class SingleInheritance {

	public static void main(String[] args) {
		
		SalaryDetails SD = new SalaryDetails(100,"vijay","vijay@gmail.com","Admin",25000); // Object Created
		SD.report();
		SD.display();
	}

}
