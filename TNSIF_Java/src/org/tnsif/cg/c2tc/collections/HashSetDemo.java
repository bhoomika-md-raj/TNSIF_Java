package org.tnsif.cg.c2tc.collections;

import java.util.HashSet;

public class HashSetDemo {

	public static void main(String[] args) {
		HashSet<String> set = new HashSet<>();
		
		set.add("Apple");
		set.add("Banana");
		set.add("Cherry");
		set.add(null);
		set.add("Apple");//no duplicate
		                 //no order guarantee
		set.add(null);
		
		System.out.println("Hashset : "+ set);
	}

}
