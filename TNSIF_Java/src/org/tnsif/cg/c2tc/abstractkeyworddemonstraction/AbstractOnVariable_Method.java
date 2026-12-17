package org.tnsif.cg.c2tc.abstractkeyworddemonstraction;

abstract class Vehicle{
	abstract int getMaxSpeed(); //abstract method acts like abstract variable, there is no abstract variable
	
	void showSpeed() {
		System.out.println("Max Speed : " + getMaxSpeed());
	}
}

class Car extends Vehicle {
	int getMaxSpeed() {
		return 180;
	}
	
}

public class AbstractOnVariable_Method {

	public static void main(String[] args) {
		Car kia = new Car();
		kia.showSpeed();

	}

}
