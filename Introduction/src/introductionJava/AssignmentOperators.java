package introductionJava;

public class AssignmentOperators {

	public static void main(String[] args) {

// Assignment Operators: =, +=, -=, *=, /=, %=
		
		// a += 3 --> a = a+3;
		// a -= 5 --> a = a-5;
		// a *= 6 --> a = a*6;
		// a /= 6 --> a = a/6;
		// a %= 6 --> a = a%6;
		
		int a = 5;
		a = a+3; //a = 5+3
		System.out.println(a); //8
		
		int b = 5;
		int newValue = b+=8;
		System.out.println(newValue); //13
		
		int c = 5;
		int cValue = c-=8; //5-8=?
		System.out.println(cValue); //-3
		
	}

}
