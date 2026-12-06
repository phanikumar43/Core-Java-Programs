package com.RevisionClasses;

public class Flower {

	String name = "Jasmine";
	String color = "White";

	public static void main(String[] args) {

	}
}

class Rose extends Flower {

	String name = "Rose";
	String color = "Red";

	public static void main(String[] args) {
		System.out.println("Main Method Started From Rose");

		Rose r = new Rose();
		r.roseInfo();

		// Cannot use super in a static context
//		System.out.println("Name of the Flower: "+super.name);

		System.out.println("Main Method Ended From Rose");
	}

	void roseInfo() {
		System.out.println("Child Class data: ");
		System.out.println("Name of the Flower: " + name);
		System.out.println("Colour of the Flower: " + color);

		System.out.println("Parent Class data: ");
		System.out.println("Name of the Flower: " + super.name);
		System.out.println("Colour of the Flower: " + super.color);
	}
}