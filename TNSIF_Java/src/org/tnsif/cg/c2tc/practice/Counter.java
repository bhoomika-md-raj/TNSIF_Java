package org.tnsif.cg.c2tc.practice;

//Returning the current object

public class Counter { 
	int count = 0;
	
	Counter increment() {        // Method named increment that returns a Counter object
		count++;
		
		return this;            // return the current object
    }

	

	public static void main(String[] args) {
		Counter c = new Counter();
		
		c.increment().increment().increment();
		
		System.out.println(c.count);

	}

}

//1. Program starts at main()
//2. new Counter() creates object c with count = 0
//3. c.increment() is called
// count++ makes count = 1
// return this gives back c
//4. .increment() is called on c
// count++ makes count = 2
// return this gives back c
//5. .increment() is called on c
// count++ makes count = 3
// return this gives back c
// (this last returned object is not used)
//6. System.out.println(c.count) prints 3
//7. main() ends and the program stops
