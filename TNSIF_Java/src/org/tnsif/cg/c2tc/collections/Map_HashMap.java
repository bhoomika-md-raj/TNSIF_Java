package org.tnsif.cg.c2tc.collections;

import java.util.HashMap;
import java.util.Map;

public class Map_HashMap {

	public static void main(String[] args) {
		Map<Integer, Integer> map = new HashMap<>();
		
		map.put(1, 100);
		map.put(2, 200);
		map.put(3, 300);
		map.put(4, 400);
		
		System.out.println("Initial Map : "+ map);
		
		//retrieve a value by key
		
		int valueofkey1 = map.get(1);
		System.out.println("Value for key 1 : " + valueofkey1);
		
		//update the value
		map.put(2,  250);
		System.out.println("map after updating value for key 2 : "+ map);
		
		//remove an entry by key
		map.remove(3);
		System.out.println("Map after removing key 3 :" + map);
		
		//checking if key exists
		map.containsKey(1);
		boolean haskey1 = map.containsKey(1);
		System.out.println("map contains key 1: "+ haskey1);
		
		System.out.println(map);
		
		map.clear();
		System.out.println(map);
		
	}

}
