package com.test;

/*4. write a program of Thread, so thread1 should print 1 to 5 and thread2 should print 6 to 10?*/

public class Question2 {
	private int number = 1;
	private final int max;
	private final Object lock = new Object();
	
	public Question2(int max) {
		super();
		this.max = max;
	}
	
	public void printOdd() {
		while (true) {
			synchronized (lock) {
				while (number<= 5) {
					System.out.println("Thread1 : "+number);
					number++;
				}
				if(number > 5) {
					lock.notifyAll();
					return;
				}
				
			}
			
		}
	}
	public void printEven() {
		while (true) {
			synchronized (lock) {
				while (number> 5 && number <=max) {
					System.out.println("Thread2 : "+number);
					number++;
				}
				if(number > max) {
					lock.notifyAll();
					return;
				}
			}
			
		}
	}

	public static void main(String[] args) {
		
		Question2 evenOdd = new Question2(10);
		Thread evenThread = new Thread(evenOdd::printEven);
		Thread oddThread = new Thread(evenOdd::printOdd);
		
		evenThread.start();
		oddThread.start();
		
		
	}
}
