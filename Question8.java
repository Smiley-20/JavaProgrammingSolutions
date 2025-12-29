package com.test;

/*Write programme to find the least value in the Array ?*/

public class Question8 {
	
	public static void main(String[] args) {
		int[] ary = new int[100];
		int num = ary[0];
		for(int i = 1;i<ary.length;i++) {
			if(ary[i]<num)num = ary[i];
		}
		System.out.println(num);
	}
}
