package introductionJava;

public class WhileLoop {

	/* >> Loops controls the execution of a block of code till the time 
	 * a specific condition is met.
	 * >> Loop statement allows us to execute a statement or of statements
	 * multiple times.
	 */
	public static void main(String[] args) {
		
// While Loop:	
		int i = 1; //initialization (starting point)
		while (i <= 10) { // boolean condition (end point)
			System.out.println(i);
			i++; //increment/ decrement
		}

// Do While Loop: it will run under all circumstances
/* Syntax:
 * initialization
 * do {
 * statement or code to run
 * increment/ decrement;
 * } while(condition);
 */
		int d = 11;
		do {
			System.out.println(d);
			d++;
		}while (d <= 10);
	}

}
