package org.tnsif.cg.c2tc.InterviewQuestions.basics;

public class SmallestElement {

	public static void main(String[] args) {
		int[] arr = {10, 50, 5,20,30,40};
		
		int smallest = arr[0];
		
		for(int i=0; i<arr.length-1; i++) {
			if(arr[i] < smallest) {
				smallest = arr[i];
			}
		}
		System.out.println(smallest);
	}

}
