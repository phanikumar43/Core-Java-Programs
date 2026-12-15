package com.RevisionClasses;

import java.util.Scanner;

/// WAP to do Calculator With Methods 1)Arithmetic Operators
/// + - * / %
public class TestArithmeticOpDemo1 {

	void main(String[] args) {
		System.out.println("Main Method Started");
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter First Number: ");
		float a1 = sc.nextFloat();

		System.out.println("Enter Second Number: ");
		double a2 = sc.nextDouble();

		double sum = addition(a1, a2);
		System.out.println("Sum of two numbers are: " + sum);

		int a = 10;
		int b = 20;
		System.out.println("Addition is: " + a + b);// 1020
		System.out.println("Addition is: " + (a + b));

		// The operator - is undefined for the argument type(s) String, int
//		System.out.println("Subtraction is: "+b-a);
		System.out.println("Subtraction  --> Difference: " + (b - a));

		// BODMAS
		System.out.println("Multiplication  --> Product: " + a * b);

		int x = 98;
		int y = 4;

//		4)98(24					8)765(95
//		  96					  72	
//	  -----------			   ---------- 
//		  2(Remainder %)		  45
//								 -40
//							   ----------
//								  5

// 		2/10 --> 0 --> 2
		System.out.println("Division is --> Quotient: " + x / y);// 98/4 -->

		System.out.println("Modulus is --> Remainder: " + x % y);
	}

	double addition(float a, double b) {
		double sum = a + b;
//		System.out.println("Sum of two numbers are: "+sum);
		return sum;
	}
}