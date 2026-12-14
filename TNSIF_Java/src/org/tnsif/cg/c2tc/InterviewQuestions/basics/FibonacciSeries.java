package org.tnsif.cg.c2tc.InterviewQuestions.basics;
import java.util.Scanner;

public class FibonacciSeries {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter number of terms : ");
		int n = sc.nextInt();
		int a =0;
		int b =1;
		//int[] arr = new int[n];
		int[] arr = new int[n+1];
		
		for(int i =0; i<n; i++) {
			arr[i] = a;
			arr[i+1] = a+b;
			//int next = a+b;
			a = b;
			//b= next;
			b=arr[i+1];
		}
		
		for(int i=0; i<n; i++)
			System.out.print(arr[i]+" ");
		
	}

}
