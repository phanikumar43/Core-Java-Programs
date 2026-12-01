/*
1.Write a Java Program to Complete below requirements 
a) Take a Class VoterRegistration and with fields voterId,name age 
b) if voterId is not contains 6 digits ThrowInvalidVoterIdException 
c)if Age Less than 18 Throw MinimumAgeException
d)if name is Null NullPointerException 

If all the user information is right display message as “Vote Successfully Captured”
 */
package com.exceptionHandling;

import java.util.Scanner;

public class VoterId {

	public static void main(String[] args) throws InvalidVoterIdException, MinimumAgeException {
		System.out.println("Main Method Started");

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter VoterID: ");
		int voterid = sc.nextInt();

		System.out.println("Enter Name: ");
		sc.nextLine();
		String name = sc.nextLine();

		System.out.println("Enter Age: ");
		int age = sc.nextInt();

		try {
			if (String.valueOf(voterid).length() != 6) {
				throw new InvalidVoterIdException();
			}

			if (name == null) {
				throw new NullPointerException("Please Enter Correct Name");
			}

			if (age < 18) {
				throw new MinimumAgeException();
			}

			System.out.println("Vote Successfully Captured");
		} catch (InvalidVoterIdException E) {
			System.err.println("Please Enter Your Correct Voter ID");
		} catch (NullPointerException e) {
			System.err.println("Please Enter Correct Name: ");
		} catch (MinimumAgeException e) {
			System.err.println("Please enter Correct Age: ");
		}
		System.out.println("Main Method Ended");
		sc.close();
	}
}