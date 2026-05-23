package javaBasics;

public class ForLoop {

	public static void main(String[] args) {

		//Looping Statements: For Loop
		//i = 1, is i less than or equal to 5, if so, the value will increase by 1.
		//So now 1 is now 2 and it will loop again, is 2 less than or equal to 5, if yes, then increase by 1
		//Now it is 3 and so fourth until the condition is met of it being less than or equal to 5. 
		//As soon as it is false, the loop is broken and will no longer print after it.
		System.out.println(" -------- For Loop (Printing numbers 1 thorugh 5) -------");
		
		for (int i = 1; i<=5; i++) {    //declare a variable type, then set the condition with how you want it to increment
		System.out.print(i + " ");	//take out 'ln' so it prints in a single line and not 'Line Next'
		}
		
	}

}
