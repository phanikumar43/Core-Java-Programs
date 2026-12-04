/*
Develop a Java application for a Banking Loan Application System using custom exception handling.
The system should accept the applicant name and monthly income. 

If the monthly income is less than 25,000, the system must throw a custom exception named LoanEligibilityException with the message "Applicant is not eligible for loan approval".
If the monthly income is 25,000 or above, display "Loan Application Submitted Successfully".
Requirements:
- Create a custom exception class LoanEligibilityException.
- Create a custom Exception LowcibilException if cibil is low

- Create a LoanApplication class with appropriate data members.
- Implement a method checkeligibility() to validate the income.
- Handle the exception using try-catch.
 */
package com.exceptionHandling;

import java.util.Scanner;

public class BankingLoanApplication {

	public static void main(String[] args) throws NameException {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter Applicant Name:");
		String name = sc.nextLine();

		System.out.println("Enter Monthly Income:");
		double income = sc.nextDouble();

		System.out.println("Enter CIBIL Score:");
		int cibilScore = sc.nextInt();

		LoanApplication obj = new LoanApplication(name, income, cibilScore);

		try {
			obj.checkeligibility();
		}catch (LoanEligibilityException e) {
			System.err.println(e.getMessage());
		} catch (LowcibilException e) {
			System.err.println(e.getMessage());
		}

		sc.close();
	}
}