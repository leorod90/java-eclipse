package javaBasics;

public class BreakAndContinue {

	public static void main(String[] args) {
		
	//Break and Continue:
	//You want the loop to exit once i becomes 3 so you add an if clause with a break
		System.out.println("   --- Break Statement (Exit loop at 3) ---");
		
		for(int i=1; i<=5; i++) {
			System.out.print(i + " ");
			if(i == 3) {
				break;         //nothing will print after 3
			}
		}
	//Print 1-10 while skipping 4 and 7 but continuing through 10:
		System.out.println("                                "); //to seperate answers in console
		
		System.out.println("   --- Continue Statement (Print 1 through 10- skip 4 and 7) ---");
		
		for(int j=1; j<=10; j++) {
			if(j == 4 || j == 7) {
				continue;
			}
			
		System.out.print(j + " ");

		}
	
	}

}
