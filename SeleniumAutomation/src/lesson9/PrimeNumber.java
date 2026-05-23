package lesson9;

//Question 4, Action item 2/13

public class PrimeNumber {

	public static void main(String[] args) {
		
		int number = 5; //declared number we want to test
		boolean prime = true; //if it is prime it will be true
		
		if (number <= 1) { //anything less than or equal to 1 is automatically not prime (first test)
			prime = false;
			
		} else {// if testing passed, now do this testing
			for (int i = 2; i <= number / 2; i++) { //starting with 2, it will loop up to the number we declared which is 9
				if(number % i == 0) {
					prime = false;
					break; 
					}
				}
			}
			if (prime) {
				System.out.println(number + " is a prime number!!");
			} else {
				System.out.println(number + " is not a prime number.");
			}
			
		}
}


