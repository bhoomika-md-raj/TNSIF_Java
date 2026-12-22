package org.tnsif.cg.c2tc.collections;

import java.util.Stack;

public class StackDemo {

	public static void main(String[] args) {
		
		Stack<Integer> obj = new Stack<>();
		
		obj.push(10);
		obj.push(20);
		obj.push(30);
		
		obj.peek();
		
		obj.pop();
		
		obj.push(40);
		
		System.out.println(obj);
		
		System.out.println("Is stack empty? : " + obj.isEmpty());
		
		System.out.println("Find 20 : "+ obj.search(20));
		
		System.out.println("Find 30 : "+ obj.search(30));
		
		System.out.println("Top element : "+ obj.peek());
		
	}

}
