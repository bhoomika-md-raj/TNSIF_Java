package org.tnsif.cg.c2tc.wrapperclass;

public class WrapperClassDemo2 {
	public static void main(String[] args) {
		
		//Autoboxing : primitive to wrapper class
		byte primitivebyte = 1;
		Byte wrapperbyte = primitivebyte;
		
		System.out.println("Autoboxed byte : "+ wrapperbyte);
		 
		int primitiveInt = 5;
		Integer wrapperInt = primitiveInt;
		System.out.println("Autoboxed int : "+ wrapperInt);
		System.out.println(wrapperInt.getClass());
		//System.out.println(primitiveInt.getClass()); //Cannot invoke getClass() on the primitive type int

		Integer wrapInt = 25;
		System.out.println("Autoboxed int directly without variable declaration for primitve type: "+ wrapInt);
		System.out.println(wrapInt.getClass());
		
		System.out.println("===============================");
		
		//Unboxing : wrapper class into primitive type
		
		byte unboxedbyte = wrapperbyte;
		System.out.println("Unboxed byte : "+ unboxedbyte);
		//System.out.println(unboxedbyte.getClass());//Cannot invoke getClass() on the primitive type byte

		int unboxedint = wrapInt;
		System.out.println("Unboxed int : "+ unboxedint);
	}

}
