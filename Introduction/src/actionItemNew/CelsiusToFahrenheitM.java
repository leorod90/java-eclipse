package actionItemNew;

public class CelsiusToFahrenheitM {

	public static void main(String[] args) {
		//Create an object of the class
		CelsiusToFahrenheitM value = new CelsiusToFahrenheitM(); //value is a variable, it could be anything
		System.out.println(value.convert(35)); //type 'value.' and it should automate the 'convert'
		//add the print command after ^ to get the coversion to work.
	}
	
	public int convert(int celsius) {
		int fahrenheit; //declaring a variable
		// Formula: f = (c * 9/5) + 32
		fahrenheit = ((celsius * 9/5) + 32);
		return fahrenheit; //returning the result
	}

}
