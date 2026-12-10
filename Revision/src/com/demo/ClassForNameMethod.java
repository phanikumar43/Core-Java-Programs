package com.demo;

public class ClassForNameMethod {

	public static void main(String[] args) throws ClassNotFoundException {
		Class.forName("com.demo.Collegename");

		Collegename c1 = new Collegename();
		Collegename c2 = new Collegename();
		Collegename c3 = new Collegename();

	}
}