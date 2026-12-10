package org.tnsif.cg.c2tc.oops;

class Employee{
	
	String name;
	int id;
	double salary;
	
	
	void display() {
		
		System.out.println("Employee Name : "+ name);
		System.out.println("Employee ID : "+ id);
		System.out.println("Employee Salary : "+salary);
		
	}
}
public class BeforeEncapsulation {

	public static void main(String[] args) {
		
		Employee emp = new Employee();
		emp.name = "Ram";
		emp.id = 125;
		emp.salary = 50000;
		
		emp.salary = 25000; 
		
		emp.display();
		
		

	}

}
