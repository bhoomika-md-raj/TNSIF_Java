package org.tnsif.cg.c2tc.array;
import java.util.Scanner;

public class UserInput2Darray {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		
		System.out.println("Enter number of rows:");
		int rows = scan.nextInt();
		
		System.out.println("Enter number of columns:");
		int col = scan.nextInt();
		
		int multiDimArray[][] = new int[rows][col];
		
		for(int i =0; i<rows; i++)
		{
			for(int j=0; j<col; j++)
			{
				multiDimArray[i][j] = (i+1)*(j+1);
			}
			
		}
		
		for(int i =0; i<rows; i++)
		{
			for(int j=0; j<col; j++)
			{
				System.out.print(multiDimArray[i][j] + " ");
			}
			System.out.println();
		}
		scan.close();

	}

}
