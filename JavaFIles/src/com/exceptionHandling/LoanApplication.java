package com.exceptionHandling;

public class LoanApplication {

	String applicantName;
	double monthlyIncome;
	int cibilScore;

	public LoanApplication(String applicantName, double monthlyIncome, int cibilScore) {
		this.applicantName = applicantName;
		this.monthlyIncome = monthlyIncome;
		this.cibilScore = cibilScore;
	}

	public void checkeligibility() throws LoanEligibilityException, LowcibilException, NameException {

		if (applicantName != null) {
			throw new NameException("Please Enter Your Correct Name");
		}
		if (monthlyIncome < 25000) {
			throw new LoanEligibilityException("Applicant is not eligible for loan approval");
		}

		if (cibilScore < 700) {
			throw new LowcibilException("Applicant is not eligible due to low CIBIL score");
		}

		System.out.println("Loan Application Submitted Successfully");
	}
}