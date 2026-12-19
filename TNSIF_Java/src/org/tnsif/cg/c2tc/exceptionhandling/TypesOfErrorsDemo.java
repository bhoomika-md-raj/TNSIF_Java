package org.tnsif.cg.c2tc.exceptionhandling;

public class TypesOfErrorsDemo {

	public static void main(String[] args) {
		int num1 = 12;
		int num2 = 2;
		
		int sum = add(num1, num2);
		
		//System.out.println("Sum : " + Sum); // Compilation Error
		System.out.println("Sum : " + sum);
	}
	
	public static int add(int num1, int num2) {
		return num1-num2; //Logical Error
		//return num1+num2;
		
		//FileNotFoundError, Divisible by zero errors are Runtime Error
	}

}
