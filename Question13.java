package com.test;

/*Implement your own ArrayList ? supported Add(), indexof(), contains() 
 * also implement Addall() method in your own ArrayList ?Write a method to 
 * support add(int index, int value) ? */

public class Question13 {
	static class ArrayList<T>{
		T[] obj;
		int size = 0;
		int capacity = 10;
		
		
		
		@SuppressWarnings("unchecked")
		public ArrayList() {
			super();
			obj = (T[]) new Object[capacity];
		}
		public void add(T t) {
			add(size,t);
		}
		public void add(int index, T t) {
			obj[index] = t;
			size++;
		}
		public void add(T[] t) {
			for(int i = 0;i<t.length;i++) {
				add(size,t[i]);
			}
		}
		public int indexof(T t) {
			for(int i = 0;i<obj.length;i++) {
				if(obj[i] == t) {
					return i;
				}
			}
			return -1;
		}
		public boolean contains(T t) {
			
			return (indexof(t)>=0?true:false);
		}
		
		
	}
	
	public static void main(String[] args) {
		ArrayList<Integer> aryLst = new ArrayList<>();
		
		aryLst.add(1);
		aryLst.add(5);
		aryLst.add(20);
		aryLst.add(32);
		aryLst.add(98);
		
		System.out.println(aryLst.contains(98));
		System.out.println(aryLst.contains(9));
	}
}
