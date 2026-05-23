package objectOrientedProgramming;

public class BankOfAmerica extends CentralBank {

	@Override //Specify at the rate of override
	public double interestRate() {
		return 3.25;
	}
}
