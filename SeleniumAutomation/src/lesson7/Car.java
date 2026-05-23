package lesson7;

public class Car {

	public static void main(String[] args) {

		CarBlueprint carOne = new CarBlueprint(); //created an object from class CarBlueprit
		//setting the values to the variables
		carOne.setBrand("Infinity");
		carOne.setVehicleType("SUV");
		carOne.setManufactureYear(2021);
		
		//capturing the values under a variable
		String carName1 = carOne.getBrand();
		String carType1 = carOne.getVehicleType();
		int carYear1 = carOne.getManufactureYear();
		
		//getting console output of the captured values
		System.out.println("My first car is an " + carName1);
		System.out.println("My first car is a " + carType1);
		System.out.println("My first car's manufacture year is " + carYear1);
	}
}
