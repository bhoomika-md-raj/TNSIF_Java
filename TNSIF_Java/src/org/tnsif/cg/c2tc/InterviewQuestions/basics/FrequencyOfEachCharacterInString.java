package org.tnsif.cg.c2tc.InterviewQuestions.basics;

public class FrequencyOfEachCharacterInString {

	public static void main(String[] args) {
		//String str = "Good Morning, Welcome to the Training Center";
		String str = "aabccdde";
		int count[] = new int[65636];
		
		for(int i=0; i<=str.length()-1; i++) 
			count[str.charAt(i)]++;
			
		for(int i = 0; i <=str.length()-1; i++) {
			char c = str.charAt(i);
			if(count[c] > 0) {
				System.out.print( c + " : " + count[c] + " ");
				count[c] = 0;
			}
		}
				

	}

}
