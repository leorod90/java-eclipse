package lesson5;

public class BankB extends BankA { //bankA is a super class
	
	public double interestRate() { //'double' = matching the return type from BankA
		double interestRate = 5;
		return interestRate;
	}
}
