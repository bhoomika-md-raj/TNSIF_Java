package org.tnsif.cg.c2tc.InterviewQuestions.basics;

public class DuplicateElementsInArray {

	public static void main(String[] args) {
		int arr[] = {1,2,3,2,5,1,6,3,4,1,1};
		
		for(int i=0; i<= arr.length-1; i++) {
			int count = 0;
			for(int j=0; j<i; j++) {
				if(arr[j] == arr[i]) {
					count++;
					
				}	
			}
			if(count >= 1)
				System.out.println(arr[i] + " ");
			
		}
		
		

	}

}
