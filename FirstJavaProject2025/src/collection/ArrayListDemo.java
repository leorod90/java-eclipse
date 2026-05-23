package collection;

import java.util.ArrayList;
import java.util.List;

public class ArrayListDemo {

	public static void main(String[] args) {

		System.out.println("---- Working with ArrayList ----");
		
		//Declaring and initializing an ArrayList:
		//We declared the List interface will have a string variable.
		List<String> browserList = new ArrayList<>(); //Recommended to declare with the reference to interface
		
		//Adding elements to ArrayList:
		browserList.add("Chrome"); //Remember array index starts from 0
		browserList.add("Firefox"); //Index 1
		browserList.add("Edge"); //Index 2
		browserList.add("Safari"); //Index 3
		browserList.add("Chrome"); //Index 4- accepting duplicate values
		
		//Printing out specific values:
		System.out.println(browserList.get(0)); //Chrome
		System.out.println(browserList.get(4)); //Chrome
		System.out.println(browserList.get(2)); //Edge
		
		//Add a value to a specific index from Edge to Opera:
		browserList.add(2, "Opera");
		System.out.println(browserList.get(2)); //Opera
		System.out.println();
		
		//Getting the size of an ArrayList:
		//Use the syntax: variable.size();
		browserList.size(); //Returns you the size of the arrayList (6 including Opera being added)
		System.out.println("The size of the ArrayList: " + browserList.size());
		
		//Check is a string available in the list:
		System.out.println("Contains Edge? " + browserList.contains("Edge"));
		System.out.println("Contains Opera? " + browserList.contains("Opera"));

		//Printing all the elements of the ArrayList using enhanced For Loop:
		System.out.println();
		System.out.println("Browsers in the list using enhanced For Loop:");
		//Add a variable 'browser' being retreived from browserList variable:
		for(String browser : browserList) {
			System.out.print(browser + ", ");
		}
				
		//Removing an element from the ArrayList: 
		System.out.println();
		System.out.println();
		System.out.println("--- Removing the item from the 2nd index ---");
		browserList.remove(2); //Opera (2nd index)
		System.out.println("Browsers in the list using enhanced For Loop:");
		for(String browser : browserList) {
			System.out.print(browser + ", ");
		}
		
		System.out.println();
		System.out.println();
			
		//Printing all the elements of the arrayList using traditional For Loop:
		System.out.println("Browsers in the list using traditional For Loop:");
			for(int i = 0; i < browserList.size(); i++) {
				System.out.print(browserList.get(i) + ", ");
			}
			
		//Removing an item using value:
		System.out.println(); //For blank space in console
		System.out.println(); //For blank space in console
		browserList.remove("Firefox");
		System.out.println("List of browsers after removing Firefox");
		
		for(int i = 0; i<browserList.size(); i++) {
			System.out.print(browserList.get(i) + ", ");
		}
		
		//Removing all the values from the list:
		System.out.println(); //For blank space in console
		System.out.println(); //For blank space in console
		System.out.println("Removing all the values from the list.");
		browserList.clear();
		
		//Check if the ArrayList is empty or not:
		System.out.println("The ArrayList is empty: " + browserList.isEmpty()); //true
		
		
		
	}

}
