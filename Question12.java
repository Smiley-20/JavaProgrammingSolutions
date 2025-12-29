package com.test;

import java.util.LinkedHashMap;
import java.util.Map;

/*Write a Java code to find out the number times word occurs in the given sentence?*/

public class Question12 {
	
	public static void main(String[] args) {
		String[] input = "Hi i am not here as i am".split(" ");

        Map<String, Integer> map = new LinkedHashMap<>();

        for (String ch : input) {
            map.compute(ch, (k, v) -> v == null ? 1 : v+1);
        }

        for (Integer sb : map.values()) {
            System.out.println(sb);
        }
	}
}
