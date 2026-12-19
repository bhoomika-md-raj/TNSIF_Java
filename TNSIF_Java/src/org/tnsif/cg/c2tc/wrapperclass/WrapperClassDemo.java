package org.tnsif.cg.c2tc.wrapperclass;
import java.lang;

public class WrapperClassDemo {

	public static void main(String[] args) {
		
		int quantity = 2;
		
		Integer foodQuantity = quantity;     //Auto-boxing -> to convert primitive to object
		
		System.out.println("Food quantity : " + foodQuantity);
		
		System.out.println("Data type : "+ foodQuantity.getClass().getName());
		
		int finalQuantity = foodQuantity;    //Un-boxing -> to convert object to primitive
		
		double price = 150;
		double totalPrice = finalQuantity * price;
		
		System.out.println("Total Price : "+ totalPrice);
		
	}

}
