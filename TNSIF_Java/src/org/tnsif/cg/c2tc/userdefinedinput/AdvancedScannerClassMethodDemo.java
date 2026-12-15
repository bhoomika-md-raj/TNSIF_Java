package org.tnsif.cg.c2tc.userdefinedinput;
import java.util.Scanner;

public class AdvancedScannerClassMethodDemo {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter some date(you van nubers or text");
		
		while(scan.hasNext()) {
			{
				if(scan.hasNextInt())
				{
					int intValue = scan.nextInt();
					System.out.println("Read Integer : " + intValue);
					scan.nextLine();
				}
				else if(scan.hasNextDouble()) {
					Double doubleValue = scan.nextDouble();
					System.out.println("Read Double : " + doubleValue);
					scan.nextLine();
				}
				else {
					String stringValue = scan.next();
					System.out.println("Read String : " + stringValue);
					scan.nextLine();
				}
			}
			
		}

	}

}
