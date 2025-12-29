package com.test;

import java.util.LinkedHashMap;
import java.util.Map;

/*Group all occurrences of characters according to first appearance in the given String        
Input: “occurrence”

output: “occcurreen”*/

public class Question10 {
	
	public static void main(String[] args) {
        String input = "occurrence";

        Map<Character, StringBuilder> map = new LinkedHashMap<>();

        for (char ch : input.toCharArray()) {
            map.computeIfAbsent(ch, k -> new StringBuilder()).append(ch);
        }

        StringBuilder result = new StringBuilder();
        for (StringBuilder sb : map.values()) {
            result.append(sb);
        }

        System.out.println(result.toString());
    }
}
