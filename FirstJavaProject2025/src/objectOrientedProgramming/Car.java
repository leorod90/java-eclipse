package objectOrientedProgramming;

public class Car {
	
	private String make;
	private String model;
	private int year;
	private String color;
	
	//Parameterized constructor
	public Car(String make, String model, int year, String color) {
		this.make = make;
		this.model = model;
		this.year = year;
		this.color = color;
	}

	//Getter and Setter:
	public String getMake() {
		return make;
	}
	public void setMake(String make) {
		this.make = make;
	}
	public String getModel() {
		return model;
	}
	public void setModel(String model) {
		this.model = model;
	}
	public int getYear() {
		return year;
	}
	public void setYear(int year) {
		this.year = year;
	}
	public String getColor() {
		return color;
	}
	public void setColor(String color) {
		this.color = color;
	}
	
	//Behavior Methods: startEngine, stopEngine, drive
	public void startEngine() {
		System.out.println("The " + year + " " + color + " " + make + " " + model + " engine has started.");
	}
	
	public void stopEngine() {
		System.out.println("The " + year + " " + color + " " + make + " " + model + " engine has stopped.");
	}
	
	public void drive() {
		System.out.println("The " + year + " " + color + " " + make + " " + model + " is being driven.");
	}
	
	
	public void drive(int speed) {
		System.out.println("The " + year + " " + color + " " + make + " " + model + " is driving at " + speed + "MPH.");
	}
	
	//Overloaded drive- String destination:
	public void drive(String destination) {
		System.out.println("It is being driven to the" + " " + destination + ".");
	}
}
