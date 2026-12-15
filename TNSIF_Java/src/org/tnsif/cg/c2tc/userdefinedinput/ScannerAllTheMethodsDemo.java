package org.tnsif.cg.c2tc.userdefinedinput;
import java.util.Scanner;

public class ScannerAllTheMethodsDemo {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		
		System.out.println("Enter your name");
		String name = scan.nextLine();
		
		System.out.println("Enter your age");
		int age = scan.nextInt();
		
		System.out.println("Enter your height");
		float height = scan.nextFloat();
		
		System.out.println("Are you Student?");
		boolean isStudent = scan.nextBoolean();
		
		System.out.println("Enter your Aadhar Number");
		long aadhar = scan.nextLong();
		
		scan.nextLine();
		System.out.println("Enter your favorite teacher");
		String teacher = scan.nextLine();
		
		System.out.println("Enter your hobby");
		String hobby = scan.nextLine();
		
		System.out.println("Enter your daily reading time in a minutes");
		byte readingTime = scan.nextByte();  //-128 to 127
		
		System.out.println("Enter your CGPA");
		double cgpa = scan.nextDouble();
		
		System.out.println("Enter no of siblings");
		short siblings = scan.nextShort();
		
		System.out.println("--------------------------------------");
		System.out.println("Student Information");
		System.out.println("--------------------------------------");
		
		System.out.println("Name             : " +name);
		System.out.println("Age              : " + age);
		System.out.println("Height           : " + height);
		System.out.println("Is Student?      : " + isStudent);
		System.out.println("Aadhar Number    : " + aadhar);
		System.out.println("Favorite Teacher : " + teacher );
		System.out.println("Hobby            : " + hobby);
		System.out.println("Reading Time     : " + readingTime);
		System.out.println("CGPA             : " + cgpa );
		System.out.println("Siblings         : " + siblings );
		
		
	}

}
