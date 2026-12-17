package org.tnsif.cg.c2tc.finalkeyworddemonstration;

final class AadharCard {
	long aadharNumber = 563478652489L;
	String name = "Ravi Kumar";
	String dob = "15-08-2026";
	
	void display()
	{
		System.out.println("Aadhar : "+ aadharNumber);
		System.out.println("Name   : "+ name);
		System.out.println("DoB    : "+ dob);
	}
	
}

class NewClass extends AadharCard { // ERRoR -> cannot extends(inherit) final class

}

public class FinalOnClass {

	public static void main(String[] args) {
		AadharCard ac = new AadharCard();
		ac.display();
		
	}

}
