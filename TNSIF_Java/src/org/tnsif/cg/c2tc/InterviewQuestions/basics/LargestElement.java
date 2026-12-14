package org.tnsif.cg.c2tc.InterviewQuestions.basics;

public class LargestElement {

	public static void main(String[] args) {
		int arr[] = {10, 20, 50, 30, 40};
		
		int largest = arr[0];
		
		for(int i = 0; i<=arr.length-1; i++) {
			if(arr[i] >= largest) {
				largest = arr[i];		
			}
		}
		System.out.println(largest);
	}

}
