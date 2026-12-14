package org.tnsif.cg.c2tc.InterviewQuestions.basics;

public class SecondLargest {

	public static void main(String[] args) {
		int arr[] = {10,50,30,25,40};
		
		int largest = arr[0];
		int second_largest = arr[0];
		
		for(int i=0; i<=arr.length-1; i++) {
			if(arr[i] >= largest) {
				second_largest = largest;
				largest = arr[i];
			}
			else {
				if(second_largest < largest && second_largest != largest)
					second_largest = arr[i];
			}
		}
		//System.out.println(largest);

		System.out.println(second_largest);

	}

}
