package objectOrientedProgramming;

public class Product {

/*Create a Java class named Product with the following:
 * A parameterized constructor to intialize these variables.
 * Public getter methods for all variables (e.g.getName(), getPrice(), getQuantity()).
 * A public setter method for quantity (e.g. setQuantity(int newQuantity)).
 * In a main method in a seperate class, create two product objects;
 * set a new quantity for one, and print their details using getter methods.
 */
	
	//Instance variables: Private variables cannot be accessible outside of this class
	private String name; //string is the name of the class so it starts with a capital letter
	private double price;
	private int quantity; 
	
	//Paramaterized constructor:
	public Product(String name, double price, int quantity) { //declare your parameters
		this.name = name;
		this.price = price;
		this.quantity = quantity;
	}
	
	//Getter: (methods- starts with an access modifier of public)
	//Only get method will return you something.
	public String getName() {
		return name;
	}
	public double getPrice() {
		return price;
	}
	public int getQuantity() {
		return quantity;
	}
	
	//Setter methods: for quantity- public void because there is not return.
	//This is used to set values to the variable.
	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}
	
}
