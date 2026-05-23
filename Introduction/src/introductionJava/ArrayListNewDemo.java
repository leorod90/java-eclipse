package introductionJava;

import java.util.ArrayList;

public class ArrayListNewDemo {

	public static void main(String[] args) {

		// Limitations of Array:
				// It has a fixed length. --> ArrayList
				// It contains only one data type. --> Object Class
				
				ArrayList<String> cars = new ArrayList<String>();
				
				// Assigning values to this ArrayList- type the keyword 'add()';
				
				cars.add("Audi");
				cars.add("Honda");
				cars.add("Toyota");
				cars.add("Nissan");
				cars.add("Lexus");
				
				System.out.println(cars); //will print an array in [] seperated by commas		
			}

		}



