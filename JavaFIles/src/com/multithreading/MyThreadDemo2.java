package com.multithreading;

/// extends thread & implements Runnable which approach is best ?
/// Ans:-Implements Runnable is the best option because extends Threads will stop
/// Inheritance Benefits

public class MyThreadDemo2 extends Test implements Runnable {

	public static void main(String[] args) {
		System.out.println("Main Method Started");

		MyThreadDemo2 m = new MyThreadDemo2();
		Thread t = new Thread(m);
		t.start();

		for (int i = 0; i <= 10; i++) {
			System.out.println("Main: " + i);
		}

		System.out.println("Main Method Ended");
	}

	public void run(int i) {
		System.out.println("Hello: " + i);
	}

	@Override
	public void run() {

		for (int i = 0; i <= 10; i++) {
			System.out.println("Run: " + i);
		}
	}
}