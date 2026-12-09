package org.tnsif.cg.c2tc.javabasics;

public class TypeCastingDemo {

	public static void main(String[] args) {
		
		//Shopping Cart
		
		//Implicit
		
		int quantity = 3;
		double pricePerItem = 99.50;
		double totalPrice = quantity*pricePerItem; //int->double automatically
		
		//Explicit
		
		double discount = 10.75;
		int roundedDiscount = (int)discount; //explicit
		
		double finalAmount = totalPrice-roundedDiscount;
		
		System.out.println("Online Shopping Summary");
		System.out.println("Items Bought: "+ quantity);
		System.out.println("Price per item: "+ pricePerItem);
		System.out.println("Total Price: "+ totalPrice);
		System.out.println("Discount: "+discount);
		System.out.println("Rounded discount: "+roundedDiscount);
		System.out.println("Final Amount: "+finalAmount);
		
		
		
	}

}
