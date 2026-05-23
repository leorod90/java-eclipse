package introductionJava;

public class TypeCasting {

	public static void main(String[] args) {

		// Produces a double value (random every round)
		// System.out.println(Math.random());
		double myValue = Math.random();
		System.out.println(myValue);
		
		double num = 7.56;
		System.out.println(num);
		
	// Type Casting - will give you the whole number, will NOT round
		int myIntNum = (int)(num);
		System.out.println(myIntNum);
	}

}
