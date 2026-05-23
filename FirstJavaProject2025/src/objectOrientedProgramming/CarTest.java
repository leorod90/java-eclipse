package objectOrientedProgramming;

public class CarTest {

	public static void main(String[] args) {

		Car carType1 = new Car("Toyota", "Camry", 2020, "Black");
		carType1.startEngine();
		carType1.drive(65);
		carType1.drive("park");
		carType1.stopEngine();
		
		System.out.println();
		
		//2nd Car:
		Car carType2 = new Car("Honda", "Accord", 2023, "White");
		carType2.startEngine();
		carType2.drive(60);
		carType2.drive("office");
		carType2.stopEngine();

	}

}
