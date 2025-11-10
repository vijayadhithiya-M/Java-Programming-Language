package DecisionMaking;

import java.util.Scanner;

public class Else_IF_Example {

	public static void main(String[] args) {
		
		String empId,empName,empDesignation;
		double empSalary,empAllowance=0.0,empNetsalary=0.0;
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Employee ID");
		empId = sc.next();
		System.out.println("Enter Employee Name");
		empName = sc.next();
		System.out.println("Enter Employee Designation");
		empDesignation = sc.next(); // Admin
		System.out.println("Enter Employee Salary");
		empSalary = sc.nextDouble(); // 32000
		if(empDesignation.equalsIgnoreCase("Manager")) // Sales.equals(Manager)
		{
			empAllowance=0.13;
			empNetsalary = empSalary + (empSalary*empAllowance);
		}
		else if(empDesignation.equalsIgnoreCase("Sales")) // Admin.equals(Sales)
		{
			empAllowance=0.11;
			empNetsalary = empSalary + (empSalary*empAllowance);
		}
		else if(empDesignation.equalsIgnoreCase("Executive"))
		{
			empAllowance=0.09;
			empNetsalary = empSalary + (empSalary*empAllowance);
		}
		else if(empDesignation.equalsIgnoreCase("Admin"))
		{
			empAllowance=0.04;
			empNetsalary = empSalary + (empSalary*empAllowance);
		}
		System.out.println("*****************HCL TECHNOLOGIES ************");
		System.out.println("********** SALARY SLIP ************");
		System.out.println("Employee ID " + empId);
		System.out.println("Employee Name " + empName);
		System.out.println("Employee Designation " + empDesignation);
		System.out.println("Employee salary " + empSalary);
		System.out.println("Employee Allowance " + empAllowance);
		System.out.println("Employee Net salary " + empNetsalary);
		sc.close();
	}

}



