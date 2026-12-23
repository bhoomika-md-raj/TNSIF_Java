package org.tnsif.cg.c2tc.lambdaexpression;

@FunctionalInterface
interface content{
	public void doc(String s1, String s2);
}

public class LambdaDemo1 {

	public static void main(String[] args) {
		
		content greet = (s1, s2)-> {
			System.out.println(s1 +", " + s2);
		};
		
		greet.doc("Hello", "Good Morning");

	}

}
