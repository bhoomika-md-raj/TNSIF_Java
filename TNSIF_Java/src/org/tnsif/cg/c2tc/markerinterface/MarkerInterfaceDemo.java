package org.tnsif.cg.c2tc.markerinterface;

public class MarkerInterfaceDemo {

	public static void main(String[] args) {
		
		//not able to create objects for interface
		//but, we can create objects with reference point to derived subclasses
		Registration s1 = new Student(101, "Neha", 12000, "Python");
		Registration s2 = new Student(102, "Hema", 30000, "Java");
		
		Object obj = new Object(); 
		
		if(s1 instanceof Registration) {
			System.out.println("Student is Registered");
		}
		else {
			System.out.println("Student is not Registered");
		}
		
		
		if(obj instanceof Registration) {
			System.out.println("Student is Registered");
		}
		else {
			System.out.println("Student is not Registered");
		}

	}

}
 