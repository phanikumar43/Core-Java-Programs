/*
1.Write a Java Program to complete below requirements 

a) create a class as Vechile Registration and take variables as customerAge, licenseNumber, isDriveTestQualified , amount 

b) Ask Every field data from console using Scanner class 
 Check every data If data is not found throw corresponding exceptions 

c) if licence number length is below than 8 throw InvalidLicenseNumberException 

d) if age is less than 18 throw InvalidAgeForRegistratonException 

e) ask customer to is he qualified test or not if not qualified throw DrivingTestNotQualifiedException 

f) if amount is below than 1500 throw InsufficientAmountException 


If all are given correctly display message as Registration successful 
 */
package com.exceptionHandling;

import java.util.Scanner;

public class VehicleRegistration {

	int customerAge;
	int licenseNumber;
	boolean isDriveTestQualified;
	int amount;

	public static void main(String[] args) throws InvalidAgeForRegistratonException, InvalidLicenseNumberException, DrivingTestNotQualifiedException, InsufficientAmountException {
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter Customer Age: ");
		int age = sc.nextInt();

		System.out.println("Enter License Number: ");
		String linumber = sc.next();

		System.out.println("Are You Qualified the driving test: ");
		boolean test = sc.nextBoolean();

		System.out.println("Enter the Amount: ");
		int amount = sc.nextInt();

		if(age<18) {
			throw new InvalidAgeForRegistratonException("underageException");
		}
		if(linumber.length()!=5) {
			throw new InvalidLicenseNumberException("LicenceException");
		}
		if(test != true) {
			throw new DrivingTestNotQualifiedException("NotQulaifyException");
		}
		if(amount<1500) {
			throw new InsufficientAmountException("amountException");
		}
	}
}