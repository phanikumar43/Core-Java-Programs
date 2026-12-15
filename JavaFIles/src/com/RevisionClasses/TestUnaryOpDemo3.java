package com.RevisionClasses;

//Unary Operator:-
//+ - ++ --

public class TestUnaryOpDemo3 {

	public static void main(String[] args) {
		System.out.println("Main Method Started");

		int a = 5;
		int b = 6;

		System.out.println(+a);// 5 Unary +
		System.out.println(-b);// -6 Unary -

		// ++a means Pre-Increment
		// a-- means Post-Increment

		// --a means Pre-Decrement
		// a-- means Post-Decrement

		System.out.println(++a);// a = a+1 ==> 6
		System.out.println(--b);// b = b-1 ==> 5
		System.out.println(a++);// 6 ==> a=a+1 ==> 7
		System.out.println(b--);// 5 ==> b=b-1 ==> 4

		System.out.println(++a);// 7 == a+1 == 7+1=8
		System.out.println(b--);// 4 == b-1 == 4-1=3
		System.out.println(a++);// 8 == a+1 == 8+1=9
		System.out.println(b++);// 3 == b+1 == 3+1=4
		System.out.println(++b);// 4 == 4+1=5
		System.out.println(--a);// 4 == 4-1=3
		System.out.println(++b);// 5 == 5+1=6
		System.out.println(b--);// 6 == b-1 == 6-1=5
		System.out.println(--a);// 3 == 3-1 ==2
		System.out.println(a--);// 2 == 2-1 ==1
		System.out.println(b++);// 5 == 5+1 ==6

		System.out.println("A Value is: " + a);
		System.out.println("B Value is: " + b);
		System.out.println("-----------------------------------");

		System.out.println(++a + a-- + a-- + b--);//

		System.out.println("A Value is: " + a);
		System.out.println("B Value is: " + b);
		System.out.println("-----------------------------------");

		System.out.println(a++ + ++b + --b + a-- + b++ + ++a + b++);

		System.out.println(++a + b++ - --a - a++ + b--);
	}

}