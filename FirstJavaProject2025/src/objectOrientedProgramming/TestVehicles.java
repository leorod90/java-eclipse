package objectOrientedProgramming;

import java.util.ArrayList;
import java.util.List;

public class TestVehicles {

	public static void main(String[] args) {

		System.out.println("---- Do Now Assignment ----");
		
		//Step 1: Create an ArrayList of Vehicle objects:
		//Make sure to import from java.util for no errors
		//This demonstrates Polymorphism: we declare a list of the parent type 
		//'Vehicle' and using the object of the chid and grandchild.
		List<Vehicle> vehicles = new ArrayList<>();
		
		//Add elements:
		vehicles.add(new Vehicle("Generic Motors", 2020));
		vehicles.add(new CarVehicle("Honda", 2022, "Civic", "Petrol"));
		vehicles.add(new ElectricCar("BMW", 2025, "iX", "Electric", 90));
		
		System.out.println("---- Vehicles in the List ----");
		
		//Iterate through the list using enhanced For Loop:
		//For each type of vehicle, calling start method and displayInfo method
		//Based on the vehicle type, appropriate methods will get called (Runtime Polymorphism)
		for(Vehicle v : vehicles) {
			v.start(); //Each 'v' is referring one type of vehicle/ car/ electric car (depending on iteration)
			v.displayInfo();
			
			System.out.println("------- ------- -------");
		}
	}

}
