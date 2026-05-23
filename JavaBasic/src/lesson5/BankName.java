package lesson5;

public class BankName {

	public static void main(String[] args) { //whenever you want to execute something you need a main method
		// TODO Auto-generated method stub
		
		BankA Starling = new BankA();
		BankA BankOfAmerica = new BankB(); //created an object of BankA which is called Polymorphism
		
		System.out.println("Interest rate of Starling is: "+ Starling.interestRate());
		System.out.println("Interest rate of Bank Of America is: "+ BankOfAmerica.interestRate());


	}

}
