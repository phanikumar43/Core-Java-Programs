package com.RevisionClasses;

public class Car {
	String model;
	String brand;
	String color;
	double price;
	int year;

	public Car(String model, String brand, String color, double price, int year) {
		System.out.println("5-Parameterized Constructor Called");
		this.model = model;
		this.brand = brand;
		this.color = color;
		this.price = price;
		this.year = year;
	}

	Car(String model, String brand, String color) {
		System.out.println("3-Parameterized Constructor Called");
		this.model = model;
		this.brand = brand;
		this.color = color;
	}

	Car() {
		System.out.println("No-Arg Constructor Called");
	}

	public static void main(String[] args) {
		System.out.println("Main Method Started");
		Car c = new Car("Sonet", "KIA", "RED");
		c.carInfo();

		Car c1 = new Car();
		c1.carInfo();

		Car c2 = new Car("Seltos", "KIA", "White", 1800000.00, 2026);
		c2.carInfo();

		System.out.println("Main Method Ended");
	}

	void carInfo() {
		System.out.println("Model Of the Car: " + model);
		System.out.println("Brand Of the Car: " + brand);
		System.out.println("Colour Of the Car: " + color);
		System.out.println("Price Of the Car: " + price);
		System.out.println("Year Of the Car: " + year);
		System.out.println("--------------------------------");
	}
}