package collection;

import java.util.Set;
import java.util.TreeSet;

public class TreeSetDemo {

	public static void main(String[] args) {

		System.out.println("---- TreeSet ----");
		
		//Declare a set collection: for this example you have to type out integer instead of int
		Set<Integer> numbers = new TreeSet<>();
		numbers.add(11);
		numbers.add(9);
		numbers.add(231);
		numbers.add(12);
		numbers.add(11); //Duplicate
		numbers.add(62);
		numbers.add(24361);
		
		//Prints in ascending order- lowest to highest
		System.out.println("TreeSet: " + numbers); //Will not print duplicates
		
	}

}
