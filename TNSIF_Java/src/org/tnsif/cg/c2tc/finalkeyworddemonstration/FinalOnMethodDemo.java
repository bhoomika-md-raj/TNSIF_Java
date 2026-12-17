package org.tnsif.cg.c2tc.finalkeyworddemonstration;

public class FinalOnMethodDemo {
	
	final void display() {
		System.out.println("Hello");
	}


 
class Child extends FinalOnMethodDemo {
	//@override
//	void display() {  //-> ERROR -> cannot override the final method from FinalOnMetod
//		System.out.println("Hi");
//	}
}

public static void main(String[] args) {
	
	
}
}