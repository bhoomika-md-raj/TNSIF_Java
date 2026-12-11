package org.tnsif.cg.c2tc.oops;

abstract class ATM { // any class contains abstract method , class has to be abstract
	
	void welcomeMessage() //concrete method
	 {
		 System.out.println("Welcome to the ATM");
	 }
	 
	 abstract void insertCard(); //abstract method
	 abstract void enterPin();
	 abstract void withDraw();
	 abstract void checkBalance();
	 
}

class SBI extends ATM{   // extends to make connection with abstract class
	
 //right click -> source (Alt + Shift + S) -> override/implement methods -> to generate override methods

	@Override
	void insertCard() {
		System.out.println("Card inserted successfully");
		
	}

	@Override
	void enterPin() {
		System.out.println("Pin entered sucessfully");
		
	}

	@Override
	void withDraw() {
		System.out.println("Enter your amount to withdraw");
		System.out.println("Please collect the cash");
		
	}

	@Override
	void checkBalance() {
		System.out.println("Your balance is displayed");
		
	} 
	
}


public class AbstractionDemo {

	public static void main(String[] args) {
		ATM sbi = new SBI();
		sbi.welcomeMessage();
		sbi.insertCard();
		sbi.enterPin();
		sbi.withDraw();
		sbi.checkBalance();

	}

}
