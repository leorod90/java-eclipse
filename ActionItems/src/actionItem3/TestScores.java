package actionItem3;


public class TestScores {

	public static void main(String[] args) {
		
		averageTestScores(100, 82, 77, 55, 100, 100, 0);	
	}
	
	public static void averageTestScores(int a, int b, int c, int d, int e, int f, int g) {
		double averageNumber = (a + b + c + d + e + f + g) / 7;
		System.out.println(averageNumber);

		if (averageNumber >= 90 && averageNumber <= 100) {
			System.out.println("A");
		}
		if (averageNumber >= 80 && averageNumber <= 89) {
			System.out.println("B");
		}
		if (averageNumber >= 70 && averageNumber <= 79) {
			System.out.println("C");
		}
		if (averageNumber >= 60 && averageNumber <= 69) {
			System.out.println("D");
		}
		if (averageNumber < 60) {
			System.out.println("F");
		}
		
	}

}
