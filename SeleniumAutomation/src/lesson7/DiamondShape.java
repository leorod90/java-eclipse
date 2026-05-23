package lesson7;

public class DiamondShape {

	public static void main(String[] args) {
		
		int n = 3; //number of rows
		
		for (int i = 1; i <= n; i++) {
			
			//look for the spaces before the * sign
			for (int j = 1; j <= (n-i); j++) { //number of rows minus line number 3-1=2 so there will be 2 spaces (first *)
				System.out.print(" ");
			}
			//remaning on the same line and ading '*'
			// out * starts immediately after the space we created in the previous block
			for (int k = 1; k <= (2*i)-1; k++) {
				System.out.print("*");
			}
			
		System.out.println();
		}
		
		for (int i = n-1; i >= 1; i--) { //bottom part of the diamond is two rows so it needs to n-1
			
			for(int j = 1; j <= (n-i); j++) { //number of spaces logic remains the same
				System.out.print(" ");
			}
			for (int k = 1; k <= (2*i)-1; k++) {
				System.out.print("*");
			}
			
		System.out.println();
		}
	}
}