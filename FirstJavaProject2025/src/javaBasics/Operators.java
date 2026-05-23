package javaBasics;

public class Operators {

	public static void main(String[] args) {

		/** Java Operators */
		
		//-------- Arithmetic Operators --------
		// +, -, *, /, % (modulo- remainder), ++, --
		
		int a = 10;
		int b = 3;
		System.out.println("---------- Arithmetic Operators ----------");
		System.out.println("a + b = " + (a+b)); //13
		System.out.println("a - b = " + (a-b)); //7
		System.out.println("a x b = " + (a*b)); //30
		System.out.println("a / b = " + (a/b)); //3 --it will typecast the value since the variable type is int and not double
		System.out.println("a % b = " + (a%b)); //1
		
		//Using a double variable-- will not type cast now
		double x = 10.0;
		double y = 3.0;
		System.out.println("x / y = " + (x/y)); //will show the maximum numbers for a double variable
		
		System.out.println("                          "); //add a line break for your console
		
		// ------- Relational Operators -------
		//Compare between two variables and give you a true or false value
		//== , != (not equal to), >, <, >=, <=
		//Remeber: a = 10, b = 3
				
		System.out.println("--------- Relational Operators ---------");
		System.out.println("a == b: " + (a == b)); //false
		System.out.println("a != b: " + (a != b)); //true
		System.out.println("a > b: " + (a > b)); //true
		System.out.println("a < b: " + (a < b)); //false
		System.out.println("a >= b: " + (a >= b)); //true
		System.out.println("a <= b: " + (a <= b)); //false
		
		//Line Break for console
		System.out.println("                          ");
		
		//------- Logical Operators -------
		//Returns you a boolean value/ logic 
		//&& ||
		//Remeber: a = 10, b = 3

		System.out.println("\t -------- Logical Operators -------");
		boolean condition1 = (a > 5); //true
		boolean condition2 = (b < 5); //true
		boolean condition3 = (b > 5); //false- 3 cannot be greater than 5
		
		System.out.println("condition1 && condition2: " + (condition1 && condition2)); //if both above conditions are true, then this is true
		System.out.println("condition1 && condition3: " + (condition1 && condition3)); //false
		System.out.println("!condition3: " + (!condition3)); //true
		System.out.println("!condition1: " + (!condition1)); //false

		//Line Break for console
		System.out.println("                          ");
	
		//------- Assignment Operator -------
		System.out.println("\t ------- Assignment Operators -------");
		int c = 5;
		System.out.println("Initial c: " + c);
		c +=3; //C = c + 3
		System.out.println("C after c +=3: " + c);
	
	
	
	}

}
