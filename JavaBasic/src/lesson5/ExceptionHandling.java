package lesson5;

public class ExceptionHandling {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int [] number = {6,9,8,5}; //array with a length of 4
		System.out.println("My third number is " + number[2]); //>>8
		
		try {
			System.out.println("My third number is " + number[4]);
		} catch (Exception e) {
			System.out.println("Smething went wrong! Look at your array "+e.getMessage());
		}
		
		System.out.println("My second number is " + number [1]); //>>9
		
	}

}
