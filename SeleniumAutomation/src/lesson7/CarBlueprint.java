package lesson7;

public class CarBlueprint {

	//declaring private variables
	private String brand;
	private String VehicleType;
	private int manufactureYear;
	
	//set values to above variables- mutators
	public void setBrand(String name) {
		brand = name;
	}
	public void setVehicleType(String vehicle) {
		VehicleType = vehicle;
	}
	public void setManufactureYear(int year) {
		manufactureYear = year;
	}
	
	//get the values- helps to caputure the above- accessors
	public String getBrand() { //does not pass any argument so parentheses are empty
		return brand;
	}
	public String getVehicleType() {
		return VehicleType;
	}
	public int getManufactureYear() {
		return manufactureYear;
	}
}

