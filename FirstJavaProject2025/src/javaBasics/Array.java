package javaBasics;

public class Array {

	public static void main(String[] args) {

		//Array:
		
		System.out.println("Array is a data structure used to store multiple " 
		+ "\nvalues of the same data type in a single variable.");
		int id1 = 1001, id2 = 1002, id3 = 1003, id4 = 1004; //you can seperate the same variable data types with a comma like this
		
		int [] id = new int[4]; //int is data type, id is variable and you are creating an array that contains 4 values
		id[0] = 1001;   //in an array the first position will always start from 0 not 1.
		id[1] = 1002;
		id[2] = 1003;
		id[3] = 1004;
	//	id[4] = 1005;   the 5th one cannot fit in this array since max is 4 values
		System.out.println("Value of ID1: " + id1);
		System.out.println("Value of 1st ID in the array: " + id[0]);
		
		System.out.println(id[3]); //along side the name you give the index
		
		
		//Another way to declare and assign value to the array
		int[] anotherArray = {1001, 1002, 1003, 1004, 1005};
		for (int i=0; i<5; i++) { //it will iterate for a total of 4 times since thats the max thats less than 5. Remember array starts from 0
			System.out.println("Value at index: " + i + " is: " + anotherArray[i]);
		}

	}

}
