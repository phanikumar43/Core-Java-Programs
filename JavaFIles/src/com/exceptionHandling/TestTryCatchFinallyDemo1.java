package com.exceptionHandling;

public class TestTryCatchFinallyDemo1 {

	public static void main(String[] args) {
		System.out.println("Main Method Started");

		try {
			System.out.println("In Try Block");
//			System.out.println(10/0);
//			System.out.println(10/2);
//			System.out.println(10.5/0.0); //Infinity
//			System.out.println(0/0); // AE : / by zero
			System.out.println(0.0 / 0.0); // NAN
			System.out.println(0 / 0.0);
//			System.exit(0);
			System.out.println("Hello");
//			System.exit(0);
		} catch (ArithmeticException e) {
//			System.exit(0);
			System.err.println("In Catch Block");
			System.err.println(e.getMessage());
		} finally {
			System.out.println("In Finally Block");
		}
		System.out.println("Main Method Ended");
	}
}