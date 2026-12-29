package com.multithreading;

/// Java Does not support multiple Inheritance.
/// If we extends Thread class, we will be missing one of the concept of 
/// OOPS Which is Inheritance
public class MyThreadDemo1 extends Thread {

	public static void main(String[] args) {
		System.out.println("Main Method Started");
		System.out.println(Thread.currentThread());

		MyThreadDemo1 m = new MyThreadDemo1();
		/// start() causes this thread to begin execution The Java Compiler Machine
		/// Calls the run method of this thread
		m.start();
//		m.start(); //IllegalThreadStateException

		for (int i = 0; i <= 10; i++) {
			System.out.println("Main " + i);
		}

		System.out.println("Main Method Ended");
	}

//	@Override
//	public void start() {
//		System.out.println("Start Method Called");
//	}

	@Override
	public void run() {
		Thread.currentThread().setPriority(MAX_PRIORITY);
		Thread.currentThread().setName("Nani");
		System.out.println(Thread.currentThread());

		for (int i = 0; i <= 10; i++) {
			System.out.println("Run " + i);
		}
	}
}