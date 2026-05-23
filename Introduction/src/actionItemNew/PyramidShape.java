package actionItemNew;

/** Create a shape like the folloiwng:
 * 			*
 *         ***
 *        *****
 *       *******
 */
public class PyramidShape {

	public static void main(String[] args) {

		
		int i, j, k, row = 4; //total of 4 variables declared and have initialized 1; 'row'
	
		for (i = 1; i <= row; i++ ) { //creating the outer loop
			
			for (j = i+1; j <= row; j++) { //would give you the spaces
				System.out.print("  "); //2 spaces
			}
			for (k = 1; k < i*2; k++) { //will print the star
				System.out.print("* "); //star plus space is 2 char which matches the 2 spaces above
			}
			
			System.out.println();
		}
	}

}
