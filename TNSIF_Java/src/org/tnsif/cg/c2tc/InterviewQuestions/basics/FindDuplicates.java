package org.tnsif.cg.c2tc.InterviewQuestions.basics;

public class FindDuplicates {

	public static void main(String[] args) {
		int arr[] = {1,2,4,3,2,1,5,1,2,3,6};
		
		for(int i = 0; i<arr.length; i++) {
			boolean seen = false;
			for(int k = 0; k<i; k++)
				if(arr[k] == arr[i])
					seen = true;
			if(seen)
				continue;
			for(int j = i+1; j<arr.length; j++) {
					if(arr[j] == arr[i]) {
						System.out.print(arr[i] + " ");
						break;
				}	
			}
		}
	}
}