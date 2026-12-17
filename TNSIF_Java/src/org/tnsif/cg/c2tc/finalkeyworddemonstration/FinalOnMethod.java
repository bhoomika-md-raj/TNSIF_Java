package org.tnsif.cg.c2tc.finalkeyworddemonstration;

class Bank{
	
	final void showBankRules() {
		System.out.println("Rule : Minimum balance Rs. 1000 ");
	}
	
	void intrest() {
		System.out.println("Bank intrest : 4%");
	}
}

class SavingsAccount extends Bank {
	void intrest() {
		System.out.println("Savings intrest : 6%");
	}
	
	//void showBankRules
}

public class FinalOnMethod {

	public static void main(String[] args) {
		SavingsAccount savings = new SavingsAccount();
		savings.showBankRules(); // we can call final method on child class but cannot modify or override it
		savings.intrest();

	}

}
