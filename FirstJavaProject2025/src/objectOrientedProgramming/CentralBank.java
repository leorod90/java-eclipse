package objectOrientedProgramming;

public class CentralBank {
/* Do Now:
* Create a CentralBank class containing a single method interestRate
* Create a child class named BankOfAmerica with different implementation of interestRate method
* Create a child class of CentralBank named Chase with different implementtion of interestRate method
* Create a child class of CentralBank named TDBank with different implementation of interestRate method
*
* All banks will have the same method, with inheritance relationship: Hierarchical--
* 3 banks have the same parents which is Central Bank: chils are BOA, Chase and TD
*/

	public double interestRate() {
		return 1.00;
	}
}
