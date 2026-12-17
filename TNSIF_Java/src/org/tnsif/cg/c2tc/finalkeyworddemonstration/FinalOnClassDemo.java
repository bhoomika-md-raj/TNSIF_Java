package org.tnsif.cg.c2tc.finalkeyworddemonstration;

final class Vehicle{
	int speed;
	int model;
	
	void display() {
		System.out.println("Vehicle class");
	}
}

class KIA extends Vehicle{ // ERROR : cannot subclass the final class vehicle 
}


public class FinalOnClassDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
