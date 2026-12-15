package org.tnsif.cg.c2tc.practice;

//Passing the current object to a constructor

class Address{
	Address(Person p){      // p REFERS to the passed Person object
		System.out.println("Address of "+ p.name);
	}
}

public class Person{
	String name = "Ram";
	
	void createAddress() {             // this REFERS to the current Person object
		new Address(this);            //(passes the current Person to its constructor),object PASSED: this,  constructor CALLED: Address(Person p)
	}

	public static void main(String[] args) {
		new Person().createAddress();
		
		//new Person() creates a Person object, Person() -> constructor, createAddress() CALLED on it
		
	}
}
