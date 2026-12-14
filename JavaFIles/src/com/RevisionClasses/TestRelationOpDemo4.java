package com.RevisionClasses;

//Comparison Operators or Relational Operators:-
//== != < <= > >=
// Resulted Value is boolean expression --> true or false

// == operator checks the values if the data is primitive

public class TestRelationOpDemo4 {

	public static void main(String[] args) {
		System.out.println("Main Method Started");

		Integer a = 5;
		Integer b = 5;
		System.out.println(a == b);

		Integer a6 = 135;
		Integer a7 = 135;
		System.out.println(a6 == a7);

		String s1 = "Java"; // --> SCP -->1
//		String s2="java"; // --> SCP -->1
		String s2 = "Java";

		String s3 = "Nani";
		String s4 = new String("Nani");
		System.out.println(s3 == s4);// Addresses comparison with == operator

		System.out.println(s3.equals(s4));
		System.out.println(s3.equalsIgnoreCase(s4));// Content Comparison equals or equalsIgnoreCase meant from Run-Time

		System.out.println(s1 == s2);//

		int a1 = 10;
		int b1 = 20;
		int c = 10;

		System.out.println(a != b);// true
		System.out.println(a != c);// false
		System.out.println("----------------------------------");

		System.out.println(a < b);// true
		System.out.println(a <= b);// true
		System.out.println(a <= c);// true

		System.out.println(b < c);// false
		System.out.println(b > c);// true
		System.out.println(b >= c);// true
		System.out.println(b == c);// false

		System.out.println("----------------------------------");
		float f = 5.9F;
		double f1 = 5.9D;

		float f2 = 5.34567877656558F;
		double f3 = 5.34567877656558;

		System.out.println(a == b);// false
		System.out.println(a == c);// true

		System.out.println(f);
		System.out.println(f1);
		System.out.println(f == f1);// true

		System.out.println(f2);
		System.out.println(f3);
		System.out.println(f2 == f3);// true
	}
}