package introductionJava;

public class RevisionForLoop {

	public static void main(String[] args) {

// For evry single loop you need 3 things:
// (1) Initialization, (2) end point (logic), (3) increment/ decrement
		
// For Loop:		
		for (int i = 6; i <= 10; i++) {
			System.out.println("My name is John"); // print 5 times -- 6,7,8,9,10
		}
// While loop:		
		int j = 0; 
		while (j <= 9) { //logical boolean condition
			System.out.println("It is getting better to me!");
			j++;
			}
		
// Do while loop:
		int k = 5;
		do {
			System.out.println("I love Java!");
			k++;
		} while (k <= 10); //print 6 times -- 5,6,7,8,9,10
	
	}

}
