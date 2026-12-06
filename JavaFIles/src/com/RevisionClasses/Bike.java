package com.RevisionClasses;

public class Bike {

	String model;
	String brand;
	String color;
	double price;
	int year;

	// No-Argument Constructor
	Bike() {
		this("Unknown");
		System.out.println("No-Arg Constructor Called !!");
	}

	// One-Argument Constructor
	Bike(String model) {
		this(model, "Unknown");
		System.out.println("One-Arg Constructor Called !!");
	}

	// Two-Argument Constructor
	Bike(String model, String brand) {
		this(model, brand, "White");
		System.out.println("Two-Arg Constructor Called !!");
	}

	// Three-Argument Constructor
	Bike(String model, String brand, String color) {
		this(model, brand, color, 0.0);
		System.out.println("Three-Arg Constructor Called !!");
	}

	// Four-Argument Constructor
	Bike(String model, String brand, String color, double price) {
		this(model, brand, color, price, 2020);
		System.out.println("Four-Arg Constructor Called !!");
	}

	// Five-Argument Constructor
	Bike(String model, String brand, String color, double price, int year) {

		this.model = model;
		this.brand = brand;
		this.color = color;
		this.price = price;
		this.year = year;

		System.out.println("Five-Arg Constructor Called !!");
	}

	public static void main(String[] args) {

		System.out.println("Main Method Started");

		Bike b = new Bike();
		b.bikeInfo();

		Bike b1 = new Bike("FZ-S");
		b1.bikeInfo();

		Bike b2 = new Bike("FZ-S", "Yamaha");
		b2.bikeInfo();

		Bike b3 = new Bike("FZ-S", "Yamaha", "Black");
		b3.bikeInfo();

		Bike b4 = new Bike("FZ-S", "Yamaha", "Black", 275000.00);
		b4.bikeInfo();

		Bike b5 = new Bike("FZ-S", "Yamaha", "Black", 275000.00, 2026);
		b5.bikeInfo();

		System.out.println("Main Method Ended");
	}

	void bikeInfo() {

		System.out.println("---------------------------------------");
		System.out.println("Model of the Bike: " + model);
		System.out.println("Brand of the Bike: " + brand);
		System.out.println("Colour of the Bike: " + color);
		System.out.println("Price of the Bike: " + price);
		System.out.println("Year of the Bike: " + year);
	}
}
