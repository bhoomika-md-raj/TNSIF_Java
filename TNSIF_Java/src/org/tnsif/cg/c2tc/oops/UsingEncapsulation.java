package org.tnsif.cg.c2tc.oops;

class Employee1{
	
	private String name;
	private int employeeId;
	private double salary;
	
	// right click -> source  or (Alt + Shift + S) -> Generate getters and setters methods
	
	public void setName(String name) {
		this.name = name;
	}
	public String getName() {
		return name;
	}
	
	public void setemployeeId(int employeeId) {
		this.employeeId = employeeId;
	}
	public int getemployeeId() {
		return employeeId;
	}
	
	public void setSalary(double salary) {
		this.salary = salary;
	}
	public double getSalary() {
		return salary;
	}
	
}

public class UsingEncapsulation {

	public static void main(String[] args) {
		
		Employee1 emp = new Employee1();
		emp.setemployeeId(123);
		emp.setName("Shyam");
		emp.setSalary(50500);
		
		System.out.println("Employee ID : " + emp.getemployeeId());
		System.out.println("Employee Name : " + emp.getName());
		System.out.println("Employee Salary : " + emp.getSalary());

	}

}
