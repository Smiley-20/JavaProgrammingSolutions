package com.test;

import java.util.Arrays;

/*An array contains 1 to 1000 numbers and one number is duplicated. 
 * find duplicated number ?*/

public class Question7 {
	
	public static void main(String[] args) {
		int[] ary = new int[500];
		Arrays.sort(ary);
		for(int i = 1;i<ary.length;i++) {
			if(ary[i-1] == ary[i]) {
				System.out.println(ary[i]);
				break;
			}
		}
	}
}
