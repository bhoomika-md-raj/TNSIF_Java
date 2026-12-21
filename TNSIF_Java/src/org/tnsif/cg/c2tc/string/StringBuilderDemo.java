package org.tnsif.cg.c2tc.string;

public class StringBuilderDemo {

	public static void main(String[] args) {
		StringBuilder sb = new StringBuilder("Initial Value");
		
		sb.append(" -Appended"); //add appended to the end
		sb.append(" -Again");  //add again to the end
		
		System.out.println(sb);
		
		sb.insert(15, "[insert]");
		
		System.out.println(sb);
		
		sb.replace(16, 17, "[replaced]");
		
		System.out.println(sb);
		
		sb.delete(2,  4);
		System.out.println(sb);
		
		sb.reverse();
		System.out.println(sb);
		
		System.out.println("Final stringbuilder result -> " + sb.toString());
		
	}

}
