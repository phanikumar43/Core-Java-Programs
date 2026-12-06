package com.RevisionClasses;

public class Animal extends Object {

	Animal() {
		super();
		System.out.println("Animal Constructor Called");
	}

	public static void main(String[] args) {
		System.out.println("Main Method Started From Animal");

	}

}

class Dog extends Animal {

	Dog() {
		super();
		System.out.println("Dog Constructor Called");
	}

	public static void main(String[] args) {
		System.out.println("Main Method Started From Dog ");

		Dog d = new Dog();

		System.out.println("Main Method Ended From Dog ");
	}
}