package lesson5;

public class PyramidPattern {

	public static void main(String args[]) {
		// TODO Auto-generated method stub
		
		int i, j, k, row = 4;

		for (i = 1; i <= row; i++) {

			for (j = i+1; j <= row; j++) {
				System.out.print(" ");
			}
			for (k = 1; k < (i * 2); k++) {
				System.out.print("*");
			}
			System.out.println();
		} 
		
	}
}
