package com.test;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/*Write a program for adding elements to arraylist? 
 * How will prevent not to add duplicate elements to ArrayList?*/

public class Question9 {
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		List<Integer> lst = new ArrayList<Integer>();
		while (sc.hasNext()) {
			int num = sc.nextInt();
			if(!lst.contains(num)) {
				lst.add(num);
			}
		}
		sc.close();
	}
}
