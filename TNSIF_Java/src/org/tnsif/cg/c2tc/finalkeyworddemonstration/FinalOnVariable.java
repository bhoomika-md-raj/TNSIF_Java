package org.tnsif.cg.c2tc.finalkeyworddemonstration;

public class FinalOnVariable {

	public static void main(String[] args) {
		final String Bank_Name = "ICICI Bank";
		final double Min_Balance = 1000;
		final long accountNumber = 1001;
		
		double balance = 5000;
		double withdrawAmount = 5000;
		
		System.out.println("Bank : "+ Bank_Name);
		System.out.println("Account No : " + accountNumber);
		
		//withdraw
		if(balance-withdrawAmount >= Min_Balance) {
			balance = balance-withdrawAmount;
			System.out.println("Withdraw : " + withdrawAmount);
		}
		else {
			System.out.println("Insufficient Balance");
		}
		

	}

}
