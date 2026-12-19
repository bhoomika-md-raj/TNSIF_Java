package org.tnsif.cg.c2tc.array;

public class JaggedArrayDemo {

	public static void main(String[] args) {
		
		//step 1 : declare the jagged array
		
		int[][] studentInGrade = new int[3][];
		
		//step 2 : initialize the sub array
		
		studentInGrade[0] = new int[2];  //Grade 1 has 2 students
		studentInGrade[1] = new int[3];  //Grade 2 has 3 students
		studentInGrade[2] = new int[1];  //Grade 3 has 1 students
		
		//step 3 : assign values to the elements
		
		studentInGrade[0][0] = 10; //Grade 1, student 1
		studentInGrade[0][1] = 20; //Grade 1, student 2
		
		studentInGrade[1][0] = 30; //Grade 2, student 1
		studentInGrade[1][1] = 40; //Grade 2, student 2
		studentInGrade[1][2] = 50; //Grade 2, student 3
		
		studentInGrade[2][0] = 60; //Grade 3, student 1
		
		for(int i=0; i<studentInGrade.length; i++) //iterate through each Grade -> 3
		{
			for(int j=0; j<studentInGrade[i].length; j++) //loop the each student in the grade
			{
				System.out.println("Grade " + (i+1) + " -> Student " + (j+1)+ " : " + studentInGrade[i][j]);
			}
			
		}
		
	}

}
