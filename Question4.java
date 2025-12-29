package com.test;

/*Program to add two numbers using lambda expression?*/

public class Question4 {
	
	interface SumCalculator {
	    int sum(int a, int b);
	}
	
	public static void main(String[] args) {
		SumCalculator sum = (a,b) -> a+b;
		System.out.println(sum.sum(10, 12));
	}
}
