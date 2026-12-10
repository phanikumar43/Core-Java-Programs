package com.demo;

public class Collegename {
	// Static Variable
	 String collegeName = "Nani";

	// Instance Block
	 {
		System.out.println("This is a Instance Block");
	}
	 
	 //Static Block
	 static {
		 System.out.println("This is a static block");
		 System.out.println("-------------------------------");
	 }

	// Instance Block
	String name;
	int no;

	// Constructor
	Collegename() {
		System.out.println("This is a Constructor Block");
	}

	public static void main(String[] args) {
		System.out.println("Main Method Started");
		Collegename c = new Collegename();
		c.name = "Phani";
		c.no = 123;
		System.out.println(c.name);
		System.out.println(c.no);
		System.out.println(c.collegeName);
	}
}