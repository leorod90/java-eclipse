package lesson5;

public class Factorial {

	public static void main(String[] args) {
		
		int num = 7;
		int num1 = num;
		
		if (num > 0) { // i want this function to do something
			for (int i = num - 1; i >= 1; i--) { // 7-1=6 which is 6 >=1 then 6-- which is 5
				num = num * i;
			}
			
			System.out.println("Factorial of " + num1 + " is " + num);
		}else if (num < 0) {
			System.out.println("We are not looking for the factorial of zero or negative number");
		}else {
			System.out.println("Please provide a positive integer number.");
		}
		
	}

}
