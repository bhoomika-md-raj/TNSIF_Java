package org.tnsif.cg.c2tc.exceptionhandling;

import java.io.FileNotFoundException;

public class ThrowsDemo {

	void print() //Kartik
	{
		System.out.println("Hello world");
	}
	
	void fileReading() throws FileNotFoundException { //dawood
		
		System.out.println("File Not Found");
		
	}
	
	void division() throws ArithmeticException, ClassNotFoundException //Manisha
	{
		System.out.println("Can't devide by zero");
	}
	
	public static void main(String[] args) {
		ThrowsDemo obj = new ThrowsDemo();
		obj.print();
		
		try  {
			obj.fileReading();
		} catch(Exception e) {
			System.out.println(e);
		}
		try {
			obj.division();
		}
		catch(ArithmeticException e) {
			System.out.println(e);
		}
		catch(ClassNotFoundException e) {
			System.out.println(e);
		}
	}

}
