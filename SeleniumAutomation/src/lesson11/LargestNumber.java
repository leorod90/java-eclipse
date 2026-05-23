package lesson11;

public class LargestNumber {
	/**
	 * Ques 6- Write a function that returns the largest number of a given array.
	 * E.g. if myArray = {27, 5, 89, 45, 67, 34}; it should return 89 as the largest
	 * number.
	 */
	public static void main(String[] args) {

		int[] myArray = { 65, 88, 203, 79, 507 };
		int largestNumber = 0;

		for (int i = 0; i < myArray.length; i++) { // if 0 is less than 65, then largestNumber = 65 and so forth
			if (largestNumber < myArray[i]) {
				largestNumber = myArray[i];
			}
		}
		System.out.println("The largest number of the array is: " + largestNumber);
		
		
	//part of method 2
	int[] givenArray = { 87, 89, 56, 897, 564, 632 };
	int largest = theLargestNumber(givenArray); 
	
	System.out.println("The largest number of the array is: " + largest);
	}
	
	//method 2- in order to use the method you have to call the method, you call it in the main method (above)
	public static int theLargestNumber(int [] array) { //since it is returning something (int not void)
		int largestNumber = 0;
			for (int i = 0; i < array.length; i++) { 
				
				if (largestNumber < array[i]) {
					largestNumber = array[i];
				}
			}
				return largestNumber; 
	}
	
}
