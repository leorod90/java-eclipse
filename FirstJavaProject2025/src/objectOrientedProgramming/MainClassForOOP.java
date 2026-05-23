package objectOrientedProgramming;

public class MainClassForOOP {

	public static void main(String[] args) {

		//Create an object of vehicle class:
		System.out.println("----- Testing Vehicle Class -----");
		
		Vehicle myVehicle = new Vehicle("Generic Motors", 2025);
		myVehicle.displayInfo();
		myVehicle.start();
		myVehicle.stop();
		
		System.out.println();
		
		System.out.println("----- Testing CarVehicle Class -----");
		
		//Brand and year are coming from Vehicle class and Model and fuel type is coming from CarVehicle class
		CarVehicle myCar = new CarVehicle("Honda", 2023, "Civic", "Petrol");
		myCar.displayInfo(); //Overrides
		myCar.start(); //Overrides
		myCar.accelerate(); //car specific method
		myCar.stop(); //Overrides
		
		
		System.out.println("\n----- Testing ElectricCar -----");
		ElectricCar myElectricCar = new ElectricCar("Tesla", 2024, "Model 3", "Electric" , 75);
		myElectricCar.displayInfo();
		myElectricCar.start();
		myElectricCar.charge();
		myElectricCar.accelerate();
		myElectricCar.stop();
	}

}
