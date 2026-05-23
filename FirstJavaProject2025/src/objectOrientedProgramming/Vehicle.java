package objectOrientedProgramming;

public class Vehicle {

	//Make two instance variables: Brand, year
	String brand;
	int year;
	
	//Constructor: start off with your access modifier- public
	//And then include your parameters
	public Vehicle(String brand, int year) {
		this.brand = brand;
		this.year = year;
		System.out.println("Vehicle constructor is called.");
	}
	
	//Methods:
	public void start() {
		System.out.println("Vehicle is starting.");
	}
	public void stop() {
		System.out.println("Vehicle is stopping.");
	}
	
	//Displaying instance variables here with a print statement
	public void displayInfo() {
		System.out.println("Brand: " + brand + " Year: " + year);
	}
	
}
