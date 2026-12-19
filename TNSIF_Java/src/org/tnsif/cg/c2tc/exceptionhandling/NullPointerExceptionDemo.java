package org.tnsif.cg.c2tc.exceptionhandling;

public class NullPointerExceptionDemo {

	public static void main(String[] args) {
		String str = null;
		try {
			System.out.println(str.length());
		}
		//catch(Exception e) {
		catch(NullPointerException e) {	
			System.out.println(e);
		}
	}

}
