package org.tnsif.cg.c2tc.oops;

class Bank 
{
	void getLoanInterestRate()
	{
		System.out.println("General bank interest rate");
	}
	
}

class SBI2 extends Bank 
{
	void getLoanInterestRate()
	{
		System.out.println("SBI interest rate : 7%");
	}
	
}

class HDFC extends Bank 
{
	void getLoanInterestRate()
	{
		System.out.println("HDFC interest rate : 7.6%");
	}
	
}

public class MethodOverridingDemo {

	public static void main(String[] args) {
		
		SBI2 sbi = new SBI2();
		sbi.getLoanInterestRate();
		
		HDFC hdfc = new HDFC();
		hdfc.getLoanInterestRate();
	
	}

}
