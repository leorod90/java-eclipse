package introductionJava;

public class ExceptionHandling {

	public void divide() {
		System.out.println("Before try block");
		try {
		int	result = 10 / 5;
		System.out.println(result);
		} catch (Throwable t) {
			System.out.println("Exception occured");
			t.printStackTrace();
		}
		System.out.println("After the catch block");
	}

// Exception Handling with an Array:
	public void displayArray() {
		System.out.println("Before try block");
		try {
		int [] b = new int [4];
		b[0] = 23;
		b[3] = 84;
		System.out.println(b[3]);
		} catch (Throwable t) {
			System.out.println("Error occured!");
		}
		System.out.println("After catch block");
	}
	
// Calling it in the main method:
	public static void main(String[] args) {

		ExceptionHandling e = new ExceptionHandling();
		e.divide();
		e.displayArray();
	}

}
