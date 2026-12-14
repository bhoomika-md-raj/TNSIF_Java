package org.tnsif.cg.c2tc.practice;

class Vehicle{
	int wheel;
	
	void noOfWheel() {
		System.out.println("Number of wheels");
	}
}

class Bike extends Vehicle {
	//int wheel = 2;

	@Override
	void noOfWheel() {
		//super.wheel = 2;
		wheel = 2;
		super.noOfWheel();
		System.out.println("Bike : " +wheel);
	}
}

class Car extends Vehicle {
	int wheel = 4;

	@Override
	void noOfWheel() {
		super.noOfWheel();
		System.out.println("Car : " + wheel);
	}
}

public class HierarchicalInheritancePractice {

	public static void main(String[] args) {
		Bike KTM = new Bike();
		KTM.noOfWheel();
		
		Car KIA = new Car();
		KIA.noOfWheel();
	}

}
