package com.RevisionClasses;

public class Movie {

	String director;
	String producer;
	String hero;
	String heroine;
	String name;
	double budget;

	Movie(String director, String prpducer) {
		this.director = director;
		this.producer = producer;
	}

	Movie(Movie m, String hero, String heroine) {
		this.director = m.director;
		this.producer = m.producer;
		this.hero = hero;
		this.heroine = heroine;
	}

	public static void main(String[] args) {
		System.out.println("Main Method Started");

		Movie m = new Movie("S.S.Rajamouli", "D V V");
		m.movieInfo();

		Movie m1 = new Movie(m, "Super Star Mahesh Babu", "Priyanka Chopra");
		m1.movieInfo();

		System.out.println("Main Method Ended");
	}

	void movieInfo() {
		System.out.println("Director of the Movie: " + director);
		System.out.println("Producer of the Movie: " + producer);
		System.out.println("Hero of the Movie: " + hero);
		System.out.println("Heroine of the Movie: " + heroine);
		System.out.println("Name of the Movie: " + name);
		System.out.println("Budget of the Movie: " + budget);
		System.out.println("----------------------------------------");
	}
}
