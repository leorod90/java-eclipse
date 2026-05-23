package javaBasics;

public class SwitchStatement {

	public static void main(String[] args) {

/**Switch statements are alternative to long if -if else -else ladder
 * Three important keywords: case, break, default
 * Break is essential after each case.
 *Syntax:
 * 
 * switch (statement) {  --the statement is all the probable values that would apply
 * 	case 1:         
 * 		//code to be executed
 * 		break;
 * 	case 2:
 * 		//code to be executed
 * 		break;
 * 	default:
 * 		//code to be executed
 * }	
*/	
		//Example with days of the week:
		int day = 3;
		String dayName;
		
		switch (day) { //day is for all the probable values for the week
		case 1: {
			dayName = "Monday";
			break;
		}
		case 2: {
			dayName = "Tuesday";
			break;
		}
		case 3: {
			dayName = "Wednesday";
			break;
		}
		case 4: {
			dayName = "Thursday";
			break;
		}
		case 5: {
			dayName = "Friday";
			break;
		}
		case 6: {
			dayName = "Saturday";
			break;
		}
		case 7: {
			dayName = "Sunday";
			break;
		}
		default:
			dayName = "It is not a number of the weekday!";
		}
		System.out.println("Day: " + day + " is " + dayName);
		
		
		
	}

}
