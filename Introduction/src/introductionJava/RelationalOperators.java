package introductionJava;

public class RelationalOperators {

	public static void main(String[] args) {

// Relational Operators:
// ==, !=, >, <, >=, <=
		
		int a = 10;
		int b = 20;
		
		if (a==b) {
			System.out.println(a + " and " + b + " are equal"); //this will not print because they are not equal
			System.out.println(a==b);
		}else {
			System.out.println("Those are not equal."); //will print b/c it is not equal
			System.out.println(a==b); // false 10 does not equal to 20
		}	
		
// Does not equal to !=
		int c = 30;
		int d = 30;
	// If c does not equal d print the first option, or ELSE (if it is true) print second option	
		if (c!=d) {
			System.out.println((c!=b) +" first option");
		} else {
			System.out.println((c!=b) +" second option"); // c does equal d, so second option will print
		}
	}
}

