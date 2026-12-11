package org.tnsif.cg.c2tc.oops;



class BankAccount2  // parent class
{
	double balance = 20000;
	
	void deposit(double amount)
	{
		if(amount > 0) 
		{
			balance += amount;
			System.out.println(amount + " Deposited Successfully");
			System.out.println("Balance : " + balance);
		}
		else
		{
			System.out.println("Invalid amount");
		}
	}
}

class SavingsAccount2 extends BankAccount2            //subclass
{
	void calculateInterest()
	{
		double interest = balance*5/100;
		System.out.println("Interest :" + interest);
		balance += interest;
		System.out.println("Balance : " + balance);
		
	}
}

class CurrentAccount extends BankAccount2              //subclass
{
	void withDraw(double amount)
	{
		double overdraftLimit = 10000;
		
		if(amount <= balance + overdraftLimit)
		{
			//System.out.println("Balance : " + balance);
			balance=balance-amount;
			System.out.println(amount + " Withdraw successfully");
			System.out.println("Balance : " + balance);
		}
		else
		{
			System.out.println("Insufficient Balance");
			System.out.println("Overdraft limit exceeded");
			
		}
		
	}
}
	
public class HierarchicalInheritanceDemo {

	public static void main(String[] args) {
		
		SavingsAccount2 savings = new SavingsAccount2();	
		CurrentAccount current = new CurrentAccount();
		
		System.out.println("Savings Account");
		savings.deposit(1500);
		savings.calculateInterest();
		//savings.deposit(1500);
		
		System.out.println("\n");
		
		System.out.println("Current Account");
		current.deposit(1000);
		current.withDraw(5000);
		//current.deposit(1000);
		current.withDraw(32000);
		
	}
		
}
		

