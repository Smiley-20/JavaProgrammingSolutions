package com.test;


/*Write a program to print even and odd number using 2 threads?*/

public class Question1 {
	private int number = 1;
	private final int max;
	private final Object lock = new Object();
	
	public Question1(int max) {
		super();
		this.max = max;
	}
	
	public void printOdd() {
		while (true) {
			synchronized (lock) {
				while (number<= max && number %2 == 0) {
					try {
						lock.wait();
					}
					catch(InterruptedException e) {
						Thread.currentThread().interrupt();
						return;
					}
				}
				if(number > max) {
					lock.notifyAll();
					return;
				}
				System.out.println("Odd : "+number);
				number++;
				lock.notifyAll();
			}
			
		}
	}
	public void printEven() {
		while (true) {
			synchronized (lock) {
				while (number<= max && number %2 != 0) {
					try {
						lock.wait();
					}
					catch(InterruptedException e) {
						Thread.currentThread().interrupt();
						return;
					}
				}
				if(number > max) {
					lock.notifyAll();
					return;
				}
				System.out.println("Even : "+number);
				number++;
				lock.notifyAll();
			}
			
		}
	}

	public static void main(String[] args) {
		
		Question1 evenOdd = new Question1(10);
		Thread evenThread = new Thread(evenOdd::printEven);
		Thread oddThread = new Thread(evenOdd::printOdd);
		
		evenThread.start();
		oddThread.start();
		
	}
}
