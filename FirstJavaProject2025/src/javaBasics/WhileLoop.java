package javaBasics;

public class WhileLoop {

	public static void main(String[] args) {

		//------ While Loop ------
		/*In this case we are making a decrement -- Counting down from 5
		 *Here we are using the variable count instead of 'i' from for loop- it can be anything
		 */
		System.out.println("------ While Loop: Counting down from 5 -------");
		int count = 5;                    //declare a variable
		while (count>=0) {                //add your condition
			System.out.print(count + " ");
			count --;
		}
		System.out.println();
		
	}

}
