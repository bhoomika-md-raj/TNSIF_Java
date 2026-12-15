package org.tnsif.cg.c2tc.practice;

	class Person5 {
	String name = "Bhoomi";
	
	void displayDetails() {
		System.out.println(name);
	}
}

	class Student extends Person5{
		int rollNo = 41;

		@Override
		void displayDetails() {
			super.displayDetails();
			System.out.println(rollNo);
			System.out.println("--------");
		}
		
		
	}
	
public class InheritancePractice {

	public static void main(String[] args) {
		Student std = new Student();
		std.displayDetails();
		
		Person5 p = new Person5();
		p.displayDetails();
		
	}

}
