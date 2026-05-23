package actionItemNew;

public class SumOfOddNumbers {

	public static void main(String[] args) {

		// FOR LOOP:
		int sum = 0;
			for (int i = 1; i <= 20; i++) {
				if(i % 2 != 0) {
					sum = sum + i; // 1
				}
			}
			System.out.println("Sum of odd numbers from 1 to 20 is " + sum);
		
		// DO WHILE LOOP:
		int sum2 = 0;
		int x = 0;
			do {
				if (x % 2 != 0)
				sum2 = sum2 + x;
				x++;
			} while (x <= 20);
			System.out.println("Sum of odd numbers from 1 to 20 is " + sum2);		
			}
	}


