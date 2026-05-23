package objectOrientedProgramming;

public class Calculator { //Class Name
	
	//Create a method: Method 1
	public void doAddition(int a, int b) { //pass your variables inside your parameters
		int c = a + b;
		System.out.println("Result is: " + c);
	}
	
	//Method 2: Add a second method- change your parameters by adding int c so there's no error
	public void doAddition(int a, int b, int c) { 
		int d = a + b + c;
		System.out.println("Result is: " + d);
	}
	
	//Method 3: adding 'double' to change the parameters
	public void doAddition(int a, double b) { 
		double c = a + b;
		System.out.println("Result is: " + c);
	}
	

	public static void main(String[] args) { //Main Method

		System.out.println("---- Method Overriding ----");
		
		//Create an object of calculator class:
		Calculator calc = new Calculator();
		//Use the reference variable 'calc'
		calc.doAddition(3, 7); //Method 1- 2 values
		calc.doAddition(4, 5, 6); //since this has 3 values, it will know to run method 2 from above with 3 values
		calc.doAddition(7, 3.00); //this has a double so it will know to run method 3
	}

}
