package collection;

import java.util.ArrayList;
import java.util.List;

public class ProductArrayList {

	public static void main(String[] args) {
		
		System.out.println("----- Product List -----");
		
		//Declaring and Initializing an array list:
		List<String> productList = new ArrayList<>();
		
		//Adding elements/ products:
		productList.add("Dell Laptop"); //Index 0
		productList.add("Samsung Monitor"); //Index 1
		productList.add("HP Desktop"); //Index 2
		productList.add("Apple iPhone"); //Index 3
		productList.add("Lenovo Laptop"); //Index 4
		productList.add("LG Monitor"); //Index 5
		
		//Remove a product:
		productList.remove(3); //Apple iPhone should be removed
		
		//Display all details:
		System.out.println("Products are being shown using an Enhanced For Loop after removing an item: ");
		for(String product : productList) {
			System.out.println(product);
		}	
		
	}
}