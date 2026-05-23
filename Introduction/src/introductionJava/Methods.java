package introductionJava;

public class Methods {
/** Contents of a method:
 * Access modifier/ non access modifier
 * Return type
 * Method name
 * Parameters
 * Throwable
 * Method body */

//Notes:
	int i; //declaring 
	int j = 10; //declaring and initializing (assign a value) together

/**Create two methods addition and division which would either add two numbers
 * or divide two numbers.
 *These methods would accept two integer type arguments.
 *They will have int return types.
 */

// Addition Method:
	public int addition(int num1, int num2) {
		int result = num1 + num2;
		return result;	
	}
// Division Method;	
	public int division(int num1, int num2) {
		return num1/num2; //another way of returning the value
	}

// Calling both in the main method (run):
	public static void main(String[] args) {
		Methods m = new Methods();
		int sum = m.addition(67, 89); //pass any two numbers (integers)
		System.out.println("The addition of two numbers is: " + sum);
		
		int divisionValue = m.division(80, 5);
		System.out.println("The division value of two numbers is: " + divisionValue);
		
// Optional way to call a print command:
	System.out.println(m.addition(67, 89));
	System.out.println(m.division(80, 5));
		
		
	}

}
