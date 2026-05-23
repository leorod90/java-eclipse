package introductionJava;

public class EnhancedForLoop {

	public static void main(String[] args) {
		
// Creating an array called 'names'
		String[] names = {"John", "Sujith", "Srinivas", "Paul", "Mariam"};
	
		for(String variable:names) { //right hand side of the colon has your array name, left side has data type 'string' (what we have) then variable to capture all the variables
			System.out.println(variable); //captures all the values on name array under the variable
		}
		
	}

}
