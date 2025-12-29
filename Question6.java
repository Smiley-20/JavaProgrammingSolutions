package com.test;


/*Multiply array by all elements of the array except at its own index
Example:

Input: [1, 2, 3, 4]

Output: [24, 12, 8, 6]*/

public class Question6 {

	public static void main(String[] args) {
		int[] ary = {1, 2, 3, 4};
		for (int i = 0; i < ary.length; i++) {
			int num = 1;
			for (int j = 0; j < ary.length; j++) {
				if(i != j)num = num* ary[j];
			}
			System.out.print(num+" ");
		}
	}
}
