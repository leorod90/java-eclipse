package objectOrientedProgramming;

public class ElectricCar extends CarVehicle {
	
	//Attribute:
	int batteryCapacityKWH;
	
	//Create a constructor: The call the constuctor of the super class
	public ElectricCar(String brand, int year, String model, String fuelType, int batteryCapacityKWH) {
		super(brand, year, model, fuelType);
		this.batteryCapacityKWH = batteryCapacityKWH;
		System.out.println("ElectricCar constructor is called.");
	}
	
	@Override
	public void start( ) {
		System.out.println("ElectricCar " + model + " is silently starting.");
	}
	
	public void charge( ) {
		System.out.println("ElectricCar " + model + " is charging. Its battery capacity is: " + batteryCapacityKWH);
	}

	@Override
	public void displayInfo() {
		super.displayInfo();
		System.out.println("Electric car's battery capacity is: " + batteryCapacityKWH + " KWH");
		
	}
}
