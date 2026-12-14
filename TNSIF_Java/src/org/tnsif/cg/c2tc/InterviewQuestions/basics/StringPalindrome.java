package org.tnsif.cg.c2tc.InterviewQuestions.basics;
import java.util.Scanner;

public class StringPalindrome {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String str = sc.nextLine();
		
		String rev = "";
		int length = str.length()-1;
		while(length >=0) { // for(int i = str,length()-1; i>=0;i--)
			rev+= str.charAt(length);
			length--;
		}
		
		if(str.equals(rev)) { //str.equalIgnoreCase(rev)
			System.out.println("Palindrome");
		}
		else
			System.out.println("Not a Palindrome");
		
	}

}
