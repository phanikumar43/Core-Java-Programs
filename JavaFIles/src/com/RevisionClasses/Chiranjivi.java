package com.RevisionClasses;

public class Chiranjivi {

	int age;
	int moviesCount;

	{
		System.out.println("Chiranjivi Instance Block Called");
	}
	
	public Chiranjivi() {
		System.out.println("Chiranjivi No-Arg Constructor Called");
	}

	public Chiranjivi(int age, int moviesCount) {
		System.out.println("Parameterized Constructor Called");
		this.age = age;
		this.moviesCount = moviesCount;
	}

	public static void main(String[] args) {
		System.out.println("Main Method Started From Chiranjivi");
		
		Chiranjivi ch=new Chiranjivi(72,160);
	}

}

//Implicit super constructor Chiranjivi() is undefined for default constructor.
//Must define an explicit constructor

class RamCharan extends Chiranjivi {

	public RamCharan() {
		System.out.println("Constructor Called From Ram Charan");
	}

	public static void main(String[] args) {
		System.out.println("Main Method Started From Ram Charan");

		RamCharan r1 = new RamCharan();
		r1.show();
	}

	void show() {
		System.out.println("Show Method Called");
		System.out.println("Age of the Hero: " + age);
		System.out.println("Movies Count of the Hero: " + moviesCount);
	}
}