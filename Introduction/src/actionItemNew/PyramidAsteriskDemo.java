package actionItemNew;

public class PyramidAsteriskDemo {

	public static void main(String[] args) {

		int x, y, z, row = 4;
		
		for (x = 1; x <= row; x++) {
		
			for (y = x+1; y <= row; y++) {
			System.out.print(" ");
			}
			for (z = 1; z < (x * 2); z++) {
			System.out.print("*");
			}
			System.out.println();
		}
	}
}
