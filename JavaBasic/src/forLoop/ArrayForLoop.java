package forLoop;

public class ArrayForLoop {

	public static void main(String[] args) {

		int[] grades = {98, 100, 83, 90, 93}; //length of array = 5
		
		for(int i = 0; i < grades.length; i++) { //arrays start at 0, then will repeat until less than length of array
			System.out.println(grades[i]);
		}
		
		System.out.println("-----------------");

		//Nested for loop
		String [][] fancyColors = {{"Red", "Blue", "Green"},
								   {"Cyan", "Magenta", "Turquoise"}
		};
		for(int i = 0; i < 2; i++) { //i represents row, there are 2
			for(int j = 0; j < 3; j++) { //j represents column, there are 3
			System.out.println(fancyColors[i][j]);
			}
		}
	}

}
