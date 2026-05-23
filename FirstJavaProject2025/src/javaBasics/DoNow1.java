package javaBasics;

public class DoNow1 {

	public static void main(String[] args) {

/**Declare variables for product price, quantity, discount applicable, discount percentage
 * Calculate the total cost before discount
 * Use if-else statement
 * If discount applied is true, apply the discount to the total cost
 * If discount applied is false, total cost remains as it is
 * Print the total cost before and after the discount
 * Use a for loop to print a message like "Processing order item 1..." for each of the products.
 */
		//Start off by declaring your variables:
		double productPrice = 75.50;
		int quantity = 3; 
		boolean discountApplicable = true;
		double discountPercentage = 0.10;
		
		//Then you want to Calculate total cost before discount
		double totalCostBD = productPrice * quantity;
		
		//Print the intitial details
		System.out.println("Product Price: $" + productPrice);
		System.out.println("Quantity: " + quantity);
		System.out.println("Is discount applied: " + discountApplicable);
		System.out.println("Discount percentage: " + (discountPercentage *100));
		
		System.out.println("\nTotal cost before discount: $" + totalCostBD);
		
		//Using if else to apply discount if applicable:
		if(discountApplicable) {
			totalCostBD -= totalCostBD * discountPercentage;
			System.out.println("Total cost after discount: $" + totalCostBD);
		}
		
		//Looping to simulate order processing: remember quantity is 3 so it will loop 3 times
		System.out.println();
		for (int i=1; i<=quantity; i++) { //declare your int variable from 1 and it will loop 3 times since quantity was declared above
			System.out.println("Processing order item " + i + "...."); 

		}
			
		
	}
		
		
		
}
