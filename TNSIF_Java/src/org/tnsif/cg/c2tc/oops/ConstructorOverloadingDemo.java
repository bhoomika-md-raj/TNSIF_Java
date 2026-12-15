package org.tnsif.cg.c2tc.oops;

class Employee5{
	int employeeId;
	String employeeName;
	String department;
	double salary;
	
	//default constructor
	Employee5(){
//		this.employeeId = employeeId;   // no need to give , consider auto
//		this.employeeName = employeeName;
//		this.department = department;
//		this.salary = salary;
	}
	
	//constructor with 2 parameters
	Employee5(int employeeId, String name){ //String emplyeeName -> String name
		this.employeeId = employeeId;
		//this.employeeName = employeeName; // employeeName = name; -> if don't wish to use this keyword
		employeeName = name;
	}
	
	//constructor with 3 parameters
	Employee5(int employeeId, String employeeName, String department){
		this.employeeId = employeeId;
		this.employeeName = employeeName;
		this.department = department;
	}
	
	//constructor with 4 parameters
	Employee5(int employeeId, String employeeName, String department, double salary) {
		this.employeeId = employeeId;
		this.employeeName = employeeName;
		this.department = department;
		this.salary = salary;
		//salary = 34000;
	}
	
	void displayDetails() {
		System.out.println("Employee ID : " + employeeId);
		System.out.println("Employee Name : " + employeeName);
		System.out.println("Department : " + department);
		System.out.println("Salary : " + salary);
		System.out.println("-----------------------");
	}
}

public class ConstructorOverloadingDemo {

	public static void main(String[] args) {
		Employee5 emp1 = new Employee5(); 
		
		Employee5 emp2 = new Employee5(101, "Lokesh", "Sales"); 
		
		Employee5 emp3 = new Employee5(102, "Hema");
		
		Employee5 emp4 = new Employee5(103, "Suhas", "HR", 34000.0); //34000
		
		emp1.displayDetails();
		emp2.displayDetails();
		emp3.displayDetails();
		emp4.displayDetails();
	}

}
