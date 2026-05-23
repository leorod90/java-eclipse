package introductionJava;

public class RevisionControlStatement {

	public static void main(String[] args) {

// Control Statments: Helps with the execution of the code
		char alphabet = 'b';
		if (alphabet == 'c') { //boolean condition -- b is not equal to c
			System.out.println("It is a consonant"); //if true this will print
		}else {
			System.out.println("I don't konw this alphabet"); //false- so this will print
		}
		
// Second example:
		int age = 15;
		
		if (age == 21) {
			System.out.println("You can marry"); //will print IF true
		}else {
			System.out.println("You cannot get married now!"); //false statement so this will get print
		}
		
// More conditions using else if:
		int newAge = 17;
		
		if (newAge >= 21) {
			System.out.println("Go. Get married");
		}else if (newAge < 21 && newAge >= 18) {
			System.out.println("You are just there. Wait a few more years!"); 
		}else if (newAge < 18 && age >= 15) {
			System.out.println("Don't think about about marriage so early! Wait for your time.");
		}else {
			System.out.println("I did not yet think about marriage");
		}
	}

}
