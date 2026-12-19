package org.tnsif.cg.c2tc.exceptionhandling;

public class TryMultipleCatchDemo {

	public static void main(String[] args) throws ArrayIndexOutOfBoundsException,  ArithmeticException{
	//public static void main(String[] args) {
		
		int arr[] = new int[4]; //4 elements [0, 1,2,3]
		try {
			//arr[9] = 50/0;
			arr[9] = 50/2;
		}
		catch(ArithmeticException e) {
			//System.out.println(e);
			System.out.println("ArithmeticException " + e.getMessage()); // to call method obj.methodName()
		}
		catch(ArrayIndexOutOfBoundsException e) {
			System.out.println("ArrayIndexOutOfBoundsException " + e.getMessage());
		}
		

	}


}
