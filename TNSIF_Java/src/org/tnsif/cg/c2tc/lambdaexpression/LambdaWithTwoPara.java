package org.tnsif.cg.c2tc.lambdaexpression;

interface Salary{
	double calculate(double salary, double bonusPercentage);
}

public class LambdaWithTwoPara {

	public static void main(String[] args) {
		Salary Totalsalary = (salary, bonusPercentage)-> salary+(salary*bonusPercentage/100);
		
		double result = Totalsalary.calculate(40000, 10);
		
		System.out.println("Total salary after bonus : "+result);
		

	}

}
