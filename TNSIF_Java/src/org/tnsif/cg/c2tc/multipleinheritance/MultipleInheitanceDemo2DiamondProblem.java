package org.tnsif.cg.c2tc.multipleinheritance;

//Multiple inheritance Demo2
//Diamond Problem

interface PaymentService{
	default void transactionDetails() {
		System.out.println("Payment Service");
	}
}

interface BankAccount extends PaymentService {
	@Override
	default void transactionDetails() {
		System.out.println("Bank Account");
	}
}

interface UPIPayment extends PaymentService {
	@Override
	default void transactionDetails() {
		System.out.println("UPI Payment");
	}
}

class PhonePe implements BankAccount, UPIPayment {

	@Override
	public void transactionDetails() {
		System.out.println("PhonePe");
		
		BankAccount.super.transactionDetails();
		UPIPayment.super.transactionDetails();
	}
	
	
}


public class MultipleInheitanceDemo2DiamondProblem {

	public static void main(String[] args) {
		PhonePe pp = new PhonePe();
		pp.transactionDetails();
		

	}

}
