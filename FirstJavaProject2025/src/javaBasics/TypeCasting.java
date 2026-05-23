package javaBasics;

public class TypeCasting {

	public static void main(String[] args) {

		//Type casting- Implicit Casting: convert one data into another data type
		int myInt = 10; //declare your variable
		System.out.println("My int before type casting: " + myInt); //should print 10
		
		//Type Casting to double (fraction/ decimal value)
		//(Widening)- converting a smaller type of data into a bigger data type
		double myDouble = myInt;
		System.out.println("My data after type casting: " + myDouble);

//----------------------------------------------------------------------------------------		
		//Explicit Casting-
		//(Narrowing)
		double anotherDouble = 10.99;
		int anotherInt = (int)anotherDouble;
		System.out.println("Value after narrowing casting: " + anotherInt); //an integer data type cannot hold fractional values
	
		
		
	}

}
