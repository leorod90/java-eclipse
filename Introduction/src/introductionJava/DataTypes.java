package introductionJava;

public class DataTypes {

	public static void main(String[] args) {

		// byte ranges from -128 to 127
		byte myByte = 127;
		
		// short ranges from -32,768 to 32,767
		short myShort = -32768;
		
		// integer ranges from -2,147,483,648 to 2,147,483,647
		int myInt = 2147483647;
		
		// long ranges from -9,223,372,036,854,775,808
		// to 9,223,372,036,854,775,807
		long myLong = -9223372036854775808L;
		
		// float stores fractional numbers up to 6 decimal digits
		float myFloat = .123456F;
		
		// double stores fractional numbers up to 15 decimal digits
		double myDouble = .123456789123456;
		
		// boolean holds true/ false values
		boolean myBoolean = false;
		
		// char contains only characters/ letter values
		char myChar = 'R';
		
		System.out.println("My Byte is: " + myByte);
		System.out.println("My Short is: " + myShort);
		System.out.println("My Integer is " + myInt);
		System.out.println("My Long is: " + myLong);
		System.out.println("My Float is: " + myFloat);
		System.out.println("My double is: " + myDouble);
		System.out.println("My Boolean is: " + myBoolean);
		System.out.println("My Char is: " + myChar);	
		
	}

}
