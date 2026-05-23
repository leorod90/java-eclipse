package actionItemNew;

public class Pattern {

	public static void main(String[] args) {

//	System.out.println("* * * * *");
		
// Pyramid asterisks: 5 is the most amount of * you have
// Using for loop to get the above print command
	
	int num = 5;
//	for (int i = 1; i <= num; i++) {
//		System.out.print("* "); // all 5 stars will print
//		}
	
// Want to print five stars in 5 seperate lines?
//	for (int i = 1; i <= num; i++) { //outer loop
		
//		for (int j = 1; j <= num; j++) { //inner loop, takes you to the next line
//			System.out.print("* ");
//			}
//		System.out.println(); //vertical column of stars (outer loop)
//		}
	
// Drawing an increasing triangle:
// Outer loop is set to row number and inner loop is set to 'i'
	
	for (int i = 1; i <= num; i++) {
		
		for (int j = 1; j <= i; j++) {
			System.out.print("* ");
		}
		System.out.println();
	}
System.out.println("%%%%%%%%%%%%");
	
// Drawing a decreasing triangle:
//Outer loop is set to row number and inner loop also to be set to the number
	
	for (int i = 1; i <= num; i++) {
		
		for (int j = i; j <= num; j++) {
			System.out.print("* ");
		}
		System.out.println();
		}
	
System.out.println("Let us make another triangle!!");
// Drawing a triangle:
// Outer loop is set to row number and inner loop is set to 'i'
	
	for (int i = 1; i <= num; i++) {
		//To put the spaces before the star
		for (int j = i; j <= num-1; j++) { //decreasing triangle
			System.out.print(" ");
		}
		//Only to print star
		for (int k = 1; k <= i; k++) { //increasing
			System.out.print("* ");
		}
		System.out.println();
		}
	}
}
