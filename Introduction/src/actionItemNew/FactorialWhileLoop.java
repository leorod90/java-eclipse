package actionItemNew;

public class FactorialWhileLoop {

	public static void main(String[] args) {
		FactorialWhileLoop obj = new FactorialWhileLoop();
		obj.findFactorial(9);
		
	}
	
	public void findFactorial(int givenNumber) { // creating a method-- void b/c it is not returning anything
		//declaring a variable and assigning its initial value
		long factorial = 1;
		if (givenNumber < 0) { // will give you negative nnumber
			System.out.println("Cannot calculate factorial of a negative number!!");
		} else if (givenNumber <= 1) {
			System.out.println("Factorial of " + givenNumber + " is 1");
		} else {
			
//			for (int i = givenNumber; i >= 2; i--) { //factorial of 1 is 1, so make it >= 2.
//				factorial = factorial*i; //ex: 5!, 4, 3, 2 -- would run up to 2
//			}
			int i = givenNumber;
			while (i >= 2) {
				factorial = factorial*i;
				i--;
			}
			System.out.println("Factorial of " + givenNumber + " is " + factorial);
		}
	}
}
