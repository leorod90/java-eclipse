package introductionJava;

public class Array {

	public static void main(String[] args) {

// Learning array:
		int [] myArray = new int[4]; //declaring an array
		myArray[0] = 56; //assigning value to the array
		myArray[1] = 75;
		myArray[2] = 35;
		myArray[3] = 26;
		int size = myArray.length;
		System.out.println(myArray[0]);
		System.out.println(myArray[1]);
		System.out.println(myArray[2]);
		System.out.println(myArray[3]);
	
		System.out.println("The length of my array is: " + size);

// Loops: start point, end point (boolean) increment/ decrement
		for (int i=0; i < myArray.length; i++) { //i++ equals to i+1
			System.out.println(myArray[i]);
		}
		
// String Array: declaring string data type
		System.out.println("Declaring a string array:");
		String [] names = new String[3];
		names[0] = "Tom";
		names[1] = "Kid";
		names[2] = "Harry";
		
		for(int y = 0; y < 3; y++) { //You use int as a variable even for a string b/c it increments
			System.out.println(names[y]);
		}

// Another way of declaring an array
		System.out.println("Another way od declaring an array is:");
		int[] scores = {89, 67, 86, 34, 87, 79};
		for(int i = 0; i < scores.length; i++) {
			System.out.print(scores[i] + "\t"); //will allow you to print in one line
		}
		

	//	int array2[] = new int[3];
		
		// Fixed length --> ArrayList
		// One data type --> Object
		
		

	}

}
