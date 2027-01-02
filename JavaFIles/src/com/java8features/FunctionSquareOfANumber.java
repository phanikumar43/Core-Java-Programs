package com.java8features;

import java.util.function.Function;

public class FunctionSquareOfANumber {

	public static void main(String[] args) {
		System.out.println("Main Method Started");
		
		Function<Integer,Integer> f=s->s*s;
		System.out.println(f.apply(5));
	}

}