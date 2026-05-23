package exceptionHandling;

public class ExceptionHandlingDemo {

	public static void main(String[] args) {
		System.out.println("--- Exception Handling ---");
		
		//Declare an array: Highest index here is 2
		int [] numbers = {1,2,3};
		try {
		System.out.println("Accessing array element at index 9: " + numbers[2]); //Index 9 will be out of bounds: ERROR
		} catch (ArrayIndexOutOfBoundsException e) {
			e.printStackTrace();	
		} finally {
			System.out.println("I am at finally block.");
		}
		
		//Any code after will not be executed until you handle it
		//Above we used try/catch so the code should print after.
		System.out.println("After exception handling");
		
		System.out.println();
		
		//Example 2:
		try {
		int result = 10/0;
		System.out.println(result);
		} catch (Exception e) {
			System.out.println("Exception handled");
		} finally {
			System.out.println("We are at 2nd finally block.");
		}
		
		System.out.println();
		
		//Example 3: (Similar to example 2) You can have multiple catch blocks
		try {
		int result1 = 10/0;
		System.out.println(result1);
		} catch (ArrayIndexOutOfBoundsException e) {
			System.out.println("Exception Handled.");
		}
		catch (Exception e) {
			System.out.println("Exception handled using Exception class.");
		} finally {
			System.out.println("We are at 3rd finally block");
		}
	}

}
