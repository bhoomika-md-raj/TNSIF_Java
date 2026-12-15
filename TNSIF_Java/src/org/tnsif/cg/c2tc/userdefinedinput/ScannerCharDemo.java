package org.tnsif.cg.c2tc.userdefinedinput;
import java.util.Scanner;

public class ScannerCharDemo {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter a character");
		char ch = sc.next().charAt(0);
		System.out.println(ch);
		
		System.out.println("Enter 5 characters");
		char c5 = sc.next().charAt(4);
		System.out.println("Last character : " + c5);
		
		
		System.out.println("Enter a String");
		char c = sc.next().charAt(0);
		System.out.println("The first character of the string : " + c);
		
		char c3 = sc.next().charAt(3);
		System.out.println("The fourth character of the string : " + c3);
		
		sc.close();
		

	}

}
