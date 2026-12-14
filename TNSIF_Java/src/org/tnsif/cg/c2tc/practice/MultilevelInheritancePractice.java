package org.tnsif.cg.c2tc.practice;

class Person1 {
	String name = "Bhoomi";
	
	void displayDetails() {
		System.out.println("Name : " + name);
	}
}

	class Student1 extends Person1{
		int rollNo = 41;

		@Override
		void displayDetails() {
			super.displayDetails();
			System.out.println("Roll No : " +rollNo);
		}
		
		
	}
	
	class Faculty extends Student1{
		int facultyId = 123;

		@Override
		void displayDetails() {
			super.displayDetails();
			System.out.println("Faculty ID : "+facultyId);
		}	
	}
	

public class MultilevelInheritancePractice {

	public static void main(String[] args) {
		Faculty fac = new Faculty();
		fac.displayDetails();
		
	}

}
