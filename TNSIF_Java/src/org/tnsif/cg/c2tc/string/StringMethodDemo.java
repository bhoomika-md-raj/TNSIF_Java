package org.tnsif.cg.c2tc.string;

public class StringMethodDemo {

	public static void main(String[] args) {
		
		String str = "  Hello ,World! ";
		
		int l = str.length();
		System.out.println("Length : "+ l);

		char c = str.charAt(5);
		System.out.println("Char at index 5 : "+ c);
		
		String s = str.substring(6);
		System.out.println(s);
		
		String s1 = str.substring(2, 4);
		System.out.println(s1);
		
		String s2 = str.toLowerCase();
		System.out.println(s1);
		
		String s3 = str.toUpperCase();
		System.out.println(s3);
		
		String s4 = str.replace("World", "Java");
		System.out.println(s4);
		
		String s5 = str.trim();
		System.out.println(s5);
		
//		String s6 = str.reverse();
//		System.out.println(s6);
//		
		
	}

}
