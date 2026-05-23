package introductionJava;

public class BreakAndContinue {

	public static void run() {
		System.out.println("Starting");
		for (int i = 1; i <= 10; i++) {
			//if(i == 5) //created a condition, if i is equal to 5 --break.
			if(i >= 5 && i <= 7)
			//break;
			continue;
			System.out.print(i + " ");
		}
		System.out.println("End!!");
		System.out.println("How was it?");
	}
	
	public static void main(String[] args) {
		run();
	}

}
