package org.tnsif.cg.c2tc.userdefinedinput;
import java.util.Scanner;

public class AdvancedScannerMethod {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		System.out.println();
		double balance = 10000;
		
		System.out.println("Balance : "+ balance);
		
		while(scan.hasNext()) {
			{
				if(scan.hasNextInt())
				{
					int amount = scan.nextInt();
					balance = balance+amount;
					System.out.println("Deposit : " +amount+ " " + "Balance : "+balance);
				}
				else if(scan.hasNextDouble()) {
					int amount = scan.nextInt();
					balance = balance+amount;
					System.out.println("Deposit : " +amount+ " " + "Balance : "+balance);
				}
				else {
					String text = scan.next();
					if(text.equals("exit")) {
						break;
					}
					System.out.println("Invalid amount : ");
				}
			}
			
		}

	}

}
