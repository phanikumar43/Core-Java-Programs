package com.RevisionClasses;

//Parent or Super or Base
public class Human {

	String name;
	int age;

	Human() {
		System.out.println("Human Constructor Called");
	}

	Human(String name, int age) {
		this.name = name;
		this.age = age;
	}

	public static void main(String[] args) {
		System.out.println("Main Method Started From Human");
	}

}

// Child or Sub or Derived
class Person extends Human {

	{
		System.out.println("Instance Block Called");
	}

	Person() {
		super();
		System.out.println("Person Constructor Called");
	}

	Person(String name, int age) {
//		super(name,age);
		super.name = name;
		super.age = age;
		System.out.println("Two-Arg Constructor Called");
	}

	public static void main(String[] args) {
		System.out.println("Main Method Started From Person");

		Person p = new Person();
		p.info();

		Person p1 = new Person("Phani", 21);
		p1.info();
	}

	void info() {
		System.out.println("Name is: " + name);
		System.out.println("Age is: " + age);
		System.out.println("------------------------------");
	}

}