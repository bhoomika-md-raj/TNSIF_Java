package org.tnsif.cg.c2tc.super_this_instanceofDemo;

class Person{
	private String name;
	private int age;
	
//	Person(String name, int age) {
//		
//		this.name = name;
//		this.age = age;
//	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	
	void displayDetails() {
		System.out.println("Name : " + name);
		System.out.println("Age : " + age);
	}
	
}

public class ThisDemo1 {

	public static void main(String[] args) {
		//Person p1 = new Person("Ram", 25);
		Person p1 = new Person();
		p1.setName("Ram");
		p1.setAge(25);
		
		System.out.println("First Person Details");
		p1.displayDetails();
		
		Person p2 = new Person();
		//Person p2 = new Person("Sita", 23);
		p2.setName("Sita");
		p2.setAge(23);
		System.out.println("Second Person Details");
		p2.displayDetails();
		

	}

}
