package org.tnsif.cg.c2tc.InterviewQuestions.basics;
import java.util.Scanner;

public class FindDuplicatesWithScanner {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter number of elements : ");
		int n = sc.nextInt();
		int arr[] = new int[n];
		
		for(int i=0; i<n; i++)
			arr[i] = sc.nextInt();
		
		System.out.println("Array Elements : ");
		for(int i=0; i<n;i++)
			System.out.print(arr[i]+" ");
		
		System.out.println("\nDuplicate Elements : ");
		
		for(int i=0; i<n;i++) {
			boolean seen = false;
			for(int k=0; k<i; k++)
				if(arr[k] == arr[i])
					seen = true;
			if(seen)
				continue;
			for(int j=i+1; j<n; j++)
			{
				if(arr[j] == arr[i]) {
					System.out.println(arr[i] + " ");
					break;
				}
			}
		}
		
	}
}
