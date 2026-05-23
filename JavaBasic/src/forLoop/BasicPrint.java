package forLoop;

public class BasicPrint {

	public static void main(String[] args) {

		for(int i = 0; i < 3; i++) {
			System.out.println("I love dogs!");
		}
		System.out.println("--------------"); //to divide the two seperate codes in the console

		for(int i = 0; i <= 5; i++) { //starts point is 0, will repeat until less than or equal to 5.
			System.out.println(i); //will print 0 1 2 3 4 5
		}
	}

}
