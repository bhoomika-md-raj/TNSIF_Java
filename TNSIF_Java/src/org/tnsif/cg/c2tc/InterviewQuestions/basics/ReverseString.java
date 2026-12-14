package org.tnsif.cg.c2tc.InterviewQuestions.basics;

public class ReverseString {

	public static void main(String[] args) {
		String str = "Good";
		String rev = "";
		
		//int i= str.length()-1;
		
		for(int i = str.length()-1; i>=0; i--) {
		//while(i>=0) {
			rev+=str.charAt(i);
//			i--;
		}
		
		System.out.println(rev);
	}

}
