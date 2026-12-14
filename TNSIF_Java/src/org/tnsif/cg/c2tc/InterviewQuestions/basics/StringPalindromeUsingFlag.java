package org.tnsif.cg.c2tc.InterviewQuestions.basics;
import java.util.Scanner;

public class StringPalindromeUsingFlag {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String str = sc.nextLine();
		String s = str.toLowerCase();
		boolean isPalindrome = true;
		
		for(int i=0,j=str.length()-1 ;i<j; i++, j--) {
			if(s.charAt(i) != s.charAt(j))
				isPalindrome = false;	
		}
		
		System.out.println(str + (isPalindrome?" is ": " is not ") + "Palindrome");
		

	}

}
