package com.test;

import java.util.Arrays;
import java.util.Comparator;

/*Write java program to find kth highest number from the array.*/

public class Question11 {
	
	public static void main(String[] args) {
		int[] ary = {2,25,3,25,34,1,5,7,9,466,5};
		
		Arrays.stream(ary).boxed().distinct().sorted(Comparator.reverseOrder())
				.skip(3).findFirst().ifPresentOrElse(System.out::println, () -> System.out.println("K is not present"));

	}
}
