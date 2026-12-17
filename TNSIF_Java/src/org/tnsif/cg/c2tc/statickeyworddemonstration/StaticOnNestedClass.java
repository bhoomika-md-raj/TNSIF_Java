package org.tnsif.cg.c2tc.statickeyworddemonstration;

class OuterClass{
	static String staticMsg = "Hello static";
	String instanceMsg = "Hello non static";
	
	static class NestedStaticClass {
		void display() {
			// Allowed: Can directly access static members of OuterClass
			System.out.println(staticMsg);
			
			//System.out.println(instanceMsg); //cannot make static reference to non static variable
		}
	}
	
}

public class StaticOnNestedClass {

	public static void main(String[] args) {
		
		// Instantiate directly using the OuterClass name (no OuterClass object needed)
		OuterClass.NestedStaticClass nestedObj = new OuterClass.NestedStaticClass();
		nestedObj.display();
	}

}
