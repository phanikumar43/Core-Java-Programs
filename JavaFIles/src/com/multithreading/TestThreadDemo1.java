package com.multithreading;

//Synchronous
//Asynchronous
//Rules for multi-threading
public class TestThreadDemo1 extends Thread {

	public static void main(String[] args) {
		System.out.println(Thread.currentThread().getName());

		System.out.println("Main Method Started");

		TestThreadDemo1 t1 = new TestThreadDemo1();
		t1.start();

		for (int i = 0; i <= 10; i++) {
			System.out.println("Main: " + i);
		}

		System.out.println("Main Method Ended");
	}

	@Override
	public void run() {
		System.out.println(Thread.currentThread());
		System.out.println("Hello");
		for (int i = 0; i <= 10; i++) {
			System.out.println("Run: " + i);
		}
	}
}