package org.tnsif.cg.c2tc.collections;

import java.util.LinkedHashSet;

public class LinkedHashSetDemo {

	public static void main(String[] args) {
		LinkedHashSet<String> set = new LinkedHashSet<>();
		
		set.add("cherry");
		set.add("banana");
		set.add("apple");
		set.add(null); // only allow only one null value 
					//maintains order -> if you maintain order usecase
		            //how you store maintain that order
		set.add(null); //-> [cherry, banana, apple, null]
		
		System.out.println("LinkedHashSet : " + set);
		
		
	}

}
