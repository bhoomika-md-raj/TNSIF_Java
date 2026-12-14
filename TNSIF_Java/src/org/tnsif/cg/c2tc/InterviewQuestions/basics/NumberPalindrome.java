package org.tnsif.cg.c2tc.InterviewQuestions.basics;
import java.util.Scanner;

public class NumberPalindrome {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int num = sc.nextInt();
		
//		int num = 123;
		int num1 = num;
		int rev = 0;
		while(num!=0) {
			int last = num%10;
			rev = rev*10+last;
			num = num/10;
		}
		if(num1 == rev)
			System.out.println("Palindrome");
		else
			System.out.println("Not a Palindrome");
	}

}
