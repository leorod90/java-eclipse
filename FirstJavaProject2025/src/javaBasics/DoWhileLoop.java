package javaBasics;

public class DoWhileLoop {

	public static void main(String[] args) {

	//Do While Loop:
	//Execute this piece of code till the time i is less than 5
	//5 is not less than 5
		System.out.println("------ Do While Loop (At least one execution ensured) ------");
		int i = 5;
		do {
			System.out.print(i + " ");
			i--;
			
		}while (i<5); //will give you infinite results since it will give you negative values that are also less than 5
	}

}
