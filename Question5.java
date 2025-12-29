package com.test;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

/*A word is grouped if, for each letter in the word, all occurrences of that letter form exactly one consecutive sequence.
In other words, no two equal letters are separated by one or more letters that are different.

For example the words "ccazzzzbb" and "code" are grouped while "aabbbccb" is not.

String param will have atleast one char and all chars are lowercase english chars (a-z).

Example:-

ccazzzzbb – grouped return true

aabbbccb – not grouped return false*/

public class Question5 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println(groupCheck(sc.next()));
		sc.close();
	}
	public static String groupCheck(String str) {
		Set<Character> set = new HashSet<Character>();
		for(int i = 1;i<str.length();i++) {
			if(str.charAt(i-1) != str.charAt(i)) {
				set.add(str.charAt(i-1));
				if(set.contains(str.charAt(i))) {
					return "False";
				}
			}
		}
		return "True";
	}
}
