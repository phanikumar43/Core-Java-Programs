package com.RevisionClasses;

//In Any Java Class,
//If no constructors available then only 
//Java Compiler will Create a default constructor

//IMP Q)Already Java Compiler providing default constructor then why we need no-arg constructor.
// Ans-1:-
//	  To initialize the default data instead of JVM initializing 
// 	  we need to create and initialize data using no-arg constructor

// Ans-2:-
//	  Because, if the class contains any parameterized constructors then java compiler will not provide any default constructor
//	  In such cases, if we want to create normal Object without passing any values we must need to create no-arg constructor
public class Student {

	// Instance data
	int sid;
	String sname;
	String city = "Hyderabad";

	// No-Arg Constructor
	Student() {
		System.out.println("No-Arg Constructor called");
		sid = 101;
		sname = "unknown";
	}

	// Parameterized Constructor
	Student(int sid, String sname) {
		this.sid = sid;
		this.sname = sname;
	}

	public static void main(String[] args) {
		System.out.println("Main Method Started ");

		// The below object is created with the help of default constructor.
		// (No-Constructors from class)
		// The below object is created with the help of no-arg constructor.
		// (When we have a constructor in a class)
		Student s1 = new Student();
		s1.studentInfo();

		Student s2 = new Student();
		s2.studentInfo();

		Student s3 = new Student(101, "Phani");
		s3.studentInfo();

		System.out.println("Main Method Ended ");
	}

	void studentInfo() {
		System.out.println("------------------------------------");
		System.out.println("Student ID is: " + sid);
		System.out.println("Student Name is: " + sname);
		System.out.println("Student City is: " + city);
	}
}