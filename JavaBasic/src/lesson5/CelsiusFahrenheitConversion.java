package lesson5;

public class CelsiusFahrenheitConversion {

	public static void main(String[] args) {
		double myFahrenheit = convertCeslsiusToFahrenheit(30);
		System.out.println("Temperature is: "+ myFahrenheit +" degree Fahrenheit");

	}

	public static double convertCeslsiusToFahrenheit(double celsius) {
		double fahrenheit = ((celsius * 9/5) + 32);
		
	return fahrenheit;
	}
	
}
