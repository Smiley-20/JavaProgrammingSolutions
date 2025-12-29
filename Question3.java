package com.test;

import java.util.ArrayList;
import java.util.List;

/*Using Streams API filter numbers less than 5 from given List?*/

public class Question3 {
	public static void main(String[] args) {
		List<Integer> lst = new ArrayList<Integer>();
		lst.add(1);
		lst.add(4);
		lst.add(10);
		
		lst.stream()
				.filter(n -> n <5)
				.forEach(System.out::println);
	}
}
