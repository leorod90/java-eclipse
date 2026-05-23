package objectOrientedProgramming;

public class CarVehicle extends Vehicle { //keyword extends will set up the relationship
	
	String model;
	String fuelType;
	
	//Create a constructor:
	public CarVehicle(String brand, int year, String model, String fuelType) {
		super(brand, year); //calling the parent (Vehicle) constructor
		this.model = model;
		this.fuelType = fuelType;
		System.out.println("Car constructor is called.");
	} 
	
	@Override //Good practice
	public void start( ) {
		super.start();
		System.out.println("Car engine is roaring to life! (Model: " + model + ")");	
	}
	
	@Override
	public void stop() {
		System.out.println("Car engine is shutting down. (Model: " + model + ")");
	}
	
	//adding an additonal method to this child (CarVehicle) class:
	public void accelerate() {
		System.out.println("Car " + model + " is accelerating.");
	}
	
	@Override
	public void displayInfo( ) {
		super.displayInfo(); //Parent class info displays info
		System.out.println("Model: " + model + " , Fuel Type: " + fuelType);
	}
}
