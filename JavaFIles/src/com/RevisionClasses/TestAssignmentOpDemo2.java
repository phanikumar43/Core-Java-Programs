package com.RevisionClasses;

/// Assignment Operators:- = += -= /= %=
public class TestAssignmentOpDemo2 {

	public static void main(String[] args) {

		int result = 5;

		// Type mismatch: cannot convert from double to int
//		result=result+4.5;//CE
//		result=(int) (result+4.5);
		// This process is called as narrowing
		result += 4.5;// Internally Java Converts this as:-result=result+4.5
		System.out.println("Result is: " + result);// 9

//		result=result-3.5;
		result -= 3.5;
		System.out.println("Result is: " + result);// 5

//		result=result*4.3;
		result *= 4.3;
		System.out.println("Result is: " + result);// 21

//		result=result/3.5;
		result /= 3.5;
		System.out.println("Result is: " + result);// 6

//		result=result%2.5;
		result %= 2.5;
		System.out.println("Result is: " + result);// 1
	}
}