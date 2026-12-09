package com.RevisionClasses;

public class Mobile {

	String model;
	String brand;
	double price;

	public Mobile(String model, String brand, double price) {
		System.out.println("Parameterized Constructor Called");
		this.model = model;
		this.brand = brand;
		this.price = price;
	}

	Mobile(Mobile m) {
		this.model = m.model;
		this.brand = m.brand;
		this.price = m.price;
	}

	public static void main(String[] args) {
		System.out.println("Main Method Started From Mobile");

		Mobile m1 = new Mobile("17 Pro Max", "IPhone", 85000.00);
		m1.mobileInfo();

		Mobile m2 = new Mobile(m1);
		m2.mobileInfo();

		Mobile m3 = new Mobile(m2);
		m2.mobileInfo();
	}

	void mobileInfo() {
		System.out.println("Model Of the Mobile: " + model);
		System.out.println("Brand Of the Mobile: " + brand);
		System.out.println("Price Of the Mobile: " + price);
	}

}
