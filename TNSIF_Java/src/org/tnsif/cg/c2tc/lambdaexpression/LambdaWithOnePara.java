package org.tnsif.cg.c2tc.lambdaexpression;

@FunctionalInterface
interface Bonus1
{
	double calculate(double salary);
}


public class LambdaWithOnePara {

	public static void main(String[] args) {
		Bonus1 bonus = salary->salary*10/100;  
		               // it has only single argument so no need to write (), if we skip is it okay, for a single line {}

		
		double result = bonus.calculate(40000);
		
		System.out.println("Bonus : "+ result);
	}

}
