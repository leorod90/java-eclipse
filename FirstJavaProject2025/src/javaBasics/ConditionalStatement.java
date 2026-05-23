package javaBasics;

public class ConditionalStatement {

	public static void main(String[] args) {

		//Conditional Statement: if, if-else, if-else if -else, switch, loop
		
//		//If condition:
//		int age = 20;
///*		if(age > 18) {
//			System.out.println("You are elgible to vote."); //Because 20 is greater than 18, the if condition is met, then this line of code will get executed
//		}
//		
//		System.out.println("I am out of condition!"); //If the age is not greater than 18, if condition is not met (such as 10), this will print
//*/
//		
//		//If else condition:
//		//Remember: int age is set above the commented out code and you can change to see the different results.
//		if(age >= 18) { //if age is greater than or equal to 10
//			System.out.println("You are eligble to vote."); //then this applies
//		} else {
//			System.out.println("You are not eligble to vote."); //if not/ or else, then this applies
//		}
//		
//		System.out.println("I am out of condition!");
		
		
		/* Syntax of if statement:
		 * 
		 * if (condition) {
		 * code to be executed
		 * 
		 * Adding on for else if statement:
		 * } else if (condition) {
		 * 
		 * } else if (condition) {
		 * 
		 * } else {
		 * 
		 * }
		 */
	
		// --- if-else if-else ladder ---
		System.out.println("------- if-else if-else ladder -------");
		
		int score = 95;
		char grade;
		
		if (score >= 90) {
			grade = 'A';
		} else if(score >= 80) {
			grade = 'B';
		} else if (score >= 70) {
			grade = 'C';
		} else if (score >= 60) {
			grade = 'D';
		} else {
			grade = 'F';
		}
		System.out.println("Score: " + score + ", Grade: " + grade); //If your int score is 95, you should get grade A
	
	}

}
