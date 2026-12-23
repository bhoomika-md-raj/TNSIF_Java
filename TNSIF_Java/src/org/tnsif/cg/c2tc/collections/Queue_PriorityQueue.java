package org.tnsif.cg.c2tc.collections;

import java.util.PriorityQueue;
import java.util.Queue;

public class Queue_PriorityQueue {

	public static void main(String[] args) {
//		Queue<String> qp = new PriorityQueue<>();
		Queue<Integer> qp = new PriorityQueue<>(); //it sorts in ascending by built in
		
		qp.add(1);
		//qp.add(20);
//		qp.add(10);
//		qp.add(40);
		
		qp.offer(5); //use add or offer
		qp.offer(3);
		
		
		//naturally it orders the elements 
		System.out.println(qp);
		
		System.out.println(qp.poll());
		System.out.println(qp);
		
		System.out.println(qp.poll());
		System.out.println(qp);
		
		
		System.out.println(qp.poll());
		System.out.println(qp);
		
System.out.println("================");

	Queue<Integer> qp2 = new PriorityQueue<>(); //it sorts in ascending by built in
			
		qp2.offer(10); //use add or offer
		qp2.offer(2);
		qp2.offer(5); //use add or offer
		qp2.offer(6);
		
		//2, 6, 5, 10 -> binary key, it depends on the system
		
		//head of the priority has least element -> Highest priority  
		//tail of the priority has highest element -> Lowest priority                            
		
		//highest priority(lowest element) -> remove first
		
		System.out.println(qp2);
		
		System.out.println(qp2.poll()); // removal of element at front end
		System.out.println(qp2);
		
		System.out.println(qp2.poll());
		System.out.println(qp2);
		
		System.out.println(qp2.poll());
		System.out.println(qp2);
		
		System.out.println(qp2.poll());
		System.out.println(qp2);


	}

}
