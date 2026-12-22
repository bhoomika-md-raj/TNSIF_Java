package org.tnsif.cg.c2tc.collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;  // interface
import java.util.List;

class Person2
{
	String name;
	int age;
	
	Person2(String name, int age) {
		this.name = name;
		this.age = age;
	}
	
	void display() {
		System.out.println("Name : " + name +", Age : " + age);
	}
}

class NameComparator implements Comparator<Person2>
{
	@Override
	public int compare(Person2 p1, Person2 p2) { // compare is Comparator interface method
		
		return p1.name.compareTo(p2.name);  // this keyword is not used here
	}                                       // for string comparision, we need to use compareTo() method
}

class AgeComparator implements Comparator<Person2>
{

	@Override
	public int compare(Person2 p1, Person2 p2) {
		
		return Integer.compare(p1.age, p2.age);
	}
}

public class ComparatorDemo {
	public static void main(String[] args) {
		
		List<Person2> people = new ArrayList<>();
		people.add(new Person2("Sushma", 34));
		people.add(new Person2("Akash", 25));
		people.add(new Person2("Hema", 17));
		
		Collections.sort(people, new NameComparator());
		
		System.out.println("Sorted by Name : ");
		for(Person2 person : people)
		{
			person.display();
		}
		
		System.out.println("-------------------------");
		
		Collections.sort(people, new AgeComparator());
		
		System.out.println("Sorted by Age : ");
		for(Person2 person : people)
		{
			person.display();
		}
	}
}
