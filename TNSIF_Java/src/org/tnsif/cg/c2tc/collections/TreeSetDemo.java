package org.tnsif.cg.c2tc.collections;

import java.util.TreeSet;

public class TreeSetDemo {

	public static void main(String[] args) {
		TreeSet<String> set = new TreeSet<>();
		
		set.add("Cherry");
		set.add("Banana");
		set.add("Apple");
		//set.add(null); //it will not allow null value, throw exception
		                //it sort internally, alphabetically or ascending
		                //access and retrieval are fast -> sort
						//no thread safety, not synchronized
						//internally uses tree map to sort
		
		System.out.println("TreeSet : " + set);
	}

}
