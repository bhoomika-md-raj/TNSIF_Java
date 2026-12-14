package org.tnsif.cg.c2tc.practice;

public class EvenOrOdd {

	public static void main(String[] args) {
		//int num = 123;
		int num = 24;
		
		if((num&1)==0) //using Bitwise AND operator
		//if(num%2 == 0)
			System.out.println("Even Number");
		else
			System.out.println("Odd Number");

	}

}
