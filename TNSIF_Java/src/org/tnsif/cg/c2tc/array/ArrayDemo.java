package org.tnsif.cg.c2tc.array;

public class ArrayDemo {

	public static void main(String[] args) {
		
		///Static way
		int nums[] = {5, 6, 7, 8};
		System.out.println(nums[1]); //6
		System.out.println(nums[3]); //8
		
		nums[2] = 9;
		System.out.println(nums[2]); //9 , 7 changed to 9
		
		System.out.println("============================");
		
		//Dynamic way
		int arr[] = new int[4];
		arr[0] =2;
		arr[2] = 4;
		System.out.println(arr[1]); //0 -> default value
		System.out.println(arr[0]); //2
		
		arr[3] = 6;
		for(int i =0; i<arr.length; i++) { //i<=3, OR arr.length = 4, 0<4
			System.out.print(arr[i] + " "); //6
		}
	}

}
