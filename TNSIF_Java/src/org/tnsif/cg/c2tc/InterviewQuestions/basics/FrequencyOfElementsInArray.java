package org.tnsif.cg.c2tc.InterviewQuestions.basics;

public class FrequencyOfElementsInArray {

	public static void main(String[] args) {
		int[] arr = {10, 20, 30, 10, 20, 10};

		for(int i =0; i<arr.length; i++) {
			boolean seen = false;
			for(int j=0; j<i; j++) {
				if(arr[j] == arr[i]) {
					seen = true;
					break;//exits only j loop
				}
			}
			if(seen)
				continue;//goes to i++, skipping the code below
			// continue not in j or k loop, it is in i loop, so it jump's to i++
			int count = 0;
			for(int k=0; k<arr.length; k++) {
				if(arr[k] == arr[i])
				count++;
				
				//break;
			}
			System.out.println(arr[i] + " " + count);
		}
		
		
	}

}
