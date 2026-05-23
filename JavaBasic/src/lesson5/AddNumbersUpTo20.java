package lesson5;

public class AddNumbersUpTo20 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//For loop
		System.out.println("Let us do it in for loop");
		int sum = 0; //sum is variable type
		for (int i = 0; i <= 20; i++) {
			sum = sum + i; 
			System.out.println("Sum of "+ (sum - i) + " + " + i + " = " + sum);
		}

		
		//While loop
		System.out.println("Let us do it in while loop");
		int j = 0;
		int sum2 = 0;
		while (j <= 20) {
			sum2 = sum2 + j;
			System.out.println("Sum of "+ (sum2 - j) + " + " + j + " = " + sum2);
			j++;
		}

	
		//Do while loop
		System.out.println("Let us do it in do while loop");
		int k = 0;
		int sum3 = 0;
		do {
			sum3 = sum3 + k;
			System.out.println("Sum of " + (sum3 - k) + " + " + k + " = " + sum3);
			k++;
		}while (k <= 20);
		
	}
		
	
	
}
	


	