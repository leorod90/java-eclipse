package introductionJava;

public class RevisionTryCatch {

// Create a method:
// Access modifier (public), return type (void), method name (displayArray)
	public void displayArray() { 
		System.out.println("Before try block.");
		try {
		int [] array = new int [5]; //specify how much data in []
		array[0] = 56;
		array[1] = 74;
		array[2] = 92;
		array[4] = 5768; //array[5] would be out of bounds 
		System.out.println(array[0]);
		System.out.println(array[1]);
		System.out.println(array[2]);
		System.out.println(array[4]);
		} catch (Exception e) { //the class 'exception' helps you find the mistake, 'e' is a variable (can be anything)
			System.out.println(e.getMessage());
		}
		System.out.println("After catch block!");

	}
// Call it in the main method:
	public static void main(String[] args) {
		RevisionTryCatch obj = new RevisionTryCatch(); //created an object/ variable to call your class
		obj.displayArray();
		
	}

}
