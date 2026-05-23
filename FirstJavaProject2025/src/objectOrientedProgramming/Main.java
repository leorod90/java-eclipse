package objectOrientedProgramming;

public class Main {

	public static void main(String[] args) {

		//Create an object of 'Product' class:
		//Use the 'new' keyword and pass your parameters
		Product computer = new Product("Computer", 1250.99, 1);
		Product monitor = new Product("Monitor", 200.00, 1);
		
		//Setting a new quantity for one of the products:
		monitor.setQuantity(2);
		
		//Get all the details of the first product
		System.out.println("Name of the first product is: " + computer.getName());
		System.out.println("The first product's price is: " + computer.getPrice());
		System.out.println("My product's quantity is: " + computer.getQuantity());
		System.out.println("My first product is a " + computer.getName() + " which is costing me " + computer.getPrice() + 
				"$ I am buying " + computer.getQuantity() + " of this product");
	
		System.out.println(); //Gives you a space in your console
		
		System.out.println("2nd Product's quantity is: " + monitor.getQuantity());
	}

}
