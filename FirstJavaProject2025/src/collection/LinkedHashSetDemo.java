package collection;

import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

public class LinkedHashSetDemo {

	public static void main(String[] args) {

		System.out.println("--- Learning LinkedHashSet ---");
		
		Set<String> orderedUniqueId = new LinkedHashSet<>();
		
		orderedUniqueId.add("TC001");
		orderedUniqueId.add("TC003");
		orderedUniqueId.add("TC002");
		orderedUniqueId.add("TC001"); //Duplicate
		
		System.out.println("LinkedHashSet (maintains insertion order): " + orderedUniqueId); //Will ignore the duplicate and print the order it is written in 1/3/2
		System.out.println();
		
		System.out.println("--- Iterating over a Set using Iterator ---");
		
		//Make an object of an iterator class: import from java.util and enter the data type inside <>
		//Create a variable tcidIterator
		Iterator<String> tcidIterator = orderedUniqueId.iterator(); //It will return data from the class iterator
		
		//To use iterator, you need to use While Loop: In while condition you set the logic to see if it's true or false.
		//As long as it's true it will keep looping until it is false.
		while (tcidIterator.hasNext()) { //gives you true or false
			String id = tcidIterator.next(); //gives you what is next
			System.out.println("ID: " + id);
		}
		
		System.out.println("Out of while loop");

	}

}
