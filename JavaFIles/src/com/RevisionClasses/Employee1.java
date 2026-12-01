package com.RevisionClasses;

public class Employee1 {

	int eid;
	String ename;
	double esal;

	Employee1() {
		System.out.println("---------------------------");
		System.out.println("No-Arg Constructor Called !!");
		eid = 100;
		ename = "Unknown";
		esal = 10000;
	}

	// To Avoid Ambiguity and to provide better readability we should use exact names in constructors
	// If we use exact names, we must use this keyword to invoke current class object data members
	Employee1(int eid, String ename, double esal) {
//	Employee1(int id,String nm,double sl){ // Without using this keyword
		System.out.println("---------------------------");
		System.out.println("Paramerterized Constructor Called");
		this.eid = eid; // eid = eid;
		this.ename = ename; // ename = ename;
		this.esal = esal;//esal = esal;

	}

	public static void main(String[] args) {
		System.out.println("Main Method Started");
		System.out.println("Employee Information: ");

		Employee1 e1 = new Employee1();
		e1.show();

		Employee1 e2 = new Employee1(101, "Raj", 20000.00);
		e2.show();
	}

	void show() {
		System.out.println("---------------------------");
		System.out.println(eid);
		System.out.println(ename);
		System.out.println(esal);
	}
}
