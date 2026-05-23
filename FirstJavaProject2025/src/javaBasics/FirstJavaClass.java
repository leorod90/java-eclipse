package javaBasics;

public class FirstJavaClass {

	public static void main(String[] args) {

		//You can create a single line comment this way
		
		/*This is a multi line comment
		This is the main method*/
		
		/*
		System.out.println("Hello Everyone!");
		System.out.println("Welcome to Session 1 (via IDE)!");
		*/
		
//--------------------------------------------------------------------------------------
		
		//------------ Primitive Data Types -------------
		
		//-- Holds whole numbers: byte, short, int and long 
		//These are already determined, you cannot change it.
		
		//byte size 8bit: range is -128 to 127
		byte myByte = 127; //must fall within the range for no errors
		
		//short size 16bit: range is -32768 to 32767
		short myShort = 3276;
		
		//int size 32bit: range -2147483648 to 2147483647
		int myInt = 3726;
		
		//long size 64bit: range is -9223372036854775808 to 9223372036854775807
		long myLong = 9876543210L; //put an uppercase L at the end of it
		
		//---- Holds fractional values: Float, Double ----
		
		//float size 32bit: range is -/+ 3.40282347E+38
		float myFloat = 1.2345F;
		
		//double size 64bit: range is 
		double myDouble = 1.2345098788467388877;
		
		//boolean size is 1bit: value holds only True or False
		boolean myBoolean = true;
		
		//char size is 16bit: value = only single alphabet
		char myChar = 'a'; //whenever you declare a char value, you have to wrap it in single quotes
		
//-----------------------------------------------------------------------------------------------------
		
		//-------------- Non-Primitive Data Types -------------
		//string, array, any class in java
		
		String myString = "We ae learning java";
		System.out.println(myString); //You can use your variable here to appear in your console
		
	
		
		
		
	}

}
