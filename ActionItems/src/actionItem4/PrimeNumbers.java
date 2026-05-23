package actionItem4;

public class PrimeNumbers {

	public static void main(String[] args) {
		isPrime(3);
		isPrime(5);
		isPrime(20);

	}

	public static void isPrime(int num) {

		boolean prime = true;
		for (int i = 2; i <= num / 2; ++i) {

			// condition for nonprime number
			if (num % i == 0) {
				prime = false;
				break;
			}
		}

		if (prime)
			System.out.println(num + " is a prime number.");
		else
			System.out.println(num + " is not a prime number.");
	}
}
