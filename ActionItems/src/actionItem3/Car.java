package actionItem3;

public class Car {
	
	String brand;
	String vehicleType;
	int manufactureYear;

	public static void main(String[] args) {
		
		Car a = new Car();
		Car b = new Car();
		Car c = new Car();
		
		a.setBrand("BMW", "Coupe", 2001);
			System.out.println(a.getBrand());
		
		b.setBrand("Lexus", "Lexus IS", 2007);
			System.out.println(b.getBrand());
		
		c.setBrand("Nissan", "Nissan Maxima", 2015);
			System.out.println(c.getBrand());
		}
	
		public void setBrand(String placeholderBrand, String
		placeholderVehicleType, int placeholderManufactureYear) {
			
		this.brand = placeholderBrand;
		this.vehicleType = placeholderVehicleType;
		this.manufactureYear = placeholderManufactureYear;
		}
		
		public String getBrand () {
		return "Brand: "+ this.brand + ", Vehicle-type: "+ this.vehicleType +
		", Manufacture year: " + this.manufactureYear;
			
	}

}
