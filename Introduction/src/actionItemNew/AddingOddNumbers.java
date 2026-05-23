package actionItemNew;

public class AddingOddNumbers {

	public static void main(String[] args) {
		AddingOddNumbers obj = new AddingOddNumbers(); //adding an object of the class
		obj.addOddNumbers(100);
		obj.addOddNumbers_2(500);
	}
// creating a method and using FOR LOOP to add odd numbers:
	
	public void addOddNumbers (int number) {
		int sum = 0;
		for (int i = 1; i <= number; i++) {
			if (i % 2 != 0) { // if the number can be divisible by 2, it is not an odd number
				sum = sum + i;
			}
		}
		System.out.println("The sum of all the odd numbers from 0 to " + number + " is = " + sum);
	}
	
// adding odd numbers using DO WHILE LOOP:
	
	public void addOddNumbers_2(int number) {
		int sum = 0;
		int i = 1;
		do {
			if (i % 2 != 0) {
				sum = sum + i;
			}
			i++;
		} while (i <= number);
		System.out.println("The sum of all the odd numbers from 0 to " + number + " is = " + sum);
	}

}
