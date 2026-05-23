package introductionJava;

public class FahrenheitToCelcius {

	public static void main(String[] args) {
		
		int celciusValue = myValue(75);
		System.out.println("Temperature in celcius is: " + celciusValue);

	}
	
	/**This is a reusable code which is why it is outside of the main method
	 * You can change the number in the main method above to keep reusing the code
	 * to get your new answer. */
	public static int myValue(int far) { //int is the return type
	
		//formula is c/5=(f-32)/9
		// c = ((f-32)/5)*9
		int celcius;
		celcius = ((far-32)/9)*5;
		return celcius;
		
	}	

}
