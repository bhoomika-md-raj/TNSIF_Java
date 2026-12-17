package org.tnsif.cg.c2tc.abstractkeyworddemonstraction;

abstract class Shape{
	String color;
	
	//abstract int getArea();  //in override we can't modify the return type signature (type of data)
	
	abstract double getArea();
	
	void displayColor() {
		System.out.println("Color : " + color);
	}
}

class Circle extends Shape{
	double radius;
	
	Circle(double radius){
		this.radius = radius;
	}
	
	Circle(double radius, String color){
		this.radius = radius;
		this.color = color;
	}
	
	@Override
	double getArea() {
		return 3.14*radius*radius;
	}
}

public class AbstractClass {

	public static void main(String[] args) {
		
		Circle c = new Circle(2);
		c.getArea();
		c.displayColor();//null
		
	  System.out.println("Area : " + c.getArea());
	  
	  Circle c1 = new Circle(4, "red");
	  System.out.println("Area : " + c1.getArea());
	  c1.displayColor();
	  
		

	}

}
