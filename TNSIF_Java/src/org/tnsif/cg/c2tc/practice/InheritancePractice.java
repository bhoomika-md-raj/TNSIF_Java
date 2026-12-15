package org.tnsif.cg.c2tc.practice;

	class Person1 {
	String name = "Bhoomi";
	
	void displayDetails() {
		System.out.println(name);
	}
}

	class Student extends Person1{
		int rollNo = 41;

		@Override
		void displayDetails() {
			super.displayDetails();
			System.out.println(rollNo);
		}
		
		
	}
	
public class InheritancePractice {

	public static void main(String[] args) {
		Student std = new Student();
		std.displayDetails();
		
		Person p = new Person();
		p.displayDetails();
		
	}

}
