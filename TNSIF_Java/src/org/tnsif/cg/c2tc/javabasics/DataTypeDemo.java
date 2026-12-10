package org.tnsif.cg.c2tc.javabasics;

public class DataTypeDemo {

	public static void main(String[] args) {
		
		//Primitive
		int orderId = 101;
		double price = 299.99;
		boolean isDelivered = false;
		char rating = 'A';
		float deliveryDistance = 5.3f;
		long deliveryBoyMobile = 9876534545L;
		byte deliveryTime = 45;
		short restaurantID = 12;
		
		//Non-Primitive
		String CustomerName = "Anjali";
		String[] foodItems = {"Burger", "Fries", "Biriyani"};
		
		System.out.println("Order Summary");
		System.out.println("Customer Name: " + CustomerName);
		System.out.println("Order ID : " + orderId);
		System.out.println("Restaurant ID : " + restaurantID);
		System.out.println("Delivery Boy Contact : " + deliveryBoyMobile);
		System.out.println("Food Items : "+ foodItems );
		for(String item : foodItems)
		{
			System.out.println(" -"+ item);
		}
		System.out.println("Total price : "+ price);
		System.out.println("Delivery Distance : "+ deliveryDistance);
		System.out.println("Expected Date : " + deliveryTime);
		System.out.println("Is Deliverd : " + isDelivered);
		System.out.println("Rating : "+ rating);
		
	}

}
