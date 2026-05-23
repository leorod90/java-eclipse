package collection;

public class StringDemo {

	public static void main(String[] args) {
		System.out.println("---- String Essentials ----");
		
		//Declare your string variables:
		String message = "   Welcome to the Java Selenium Course!   ";
		String message2 = new String("   Welcome to the Java Selenium Course!   ");
		String browserName = "Chrome";
		String actualTile = "My home page";
		String expectedTitle = "my home page";
		String dataRow = "Alice,Smith,alice@example.com,password123";
		
		System.out.println("Original String: '" + message + "'");
		
		//Call the length() Method:
		System.out.println("Length of message: " + message.length());
		
		//trim() Method:
		String newVal = message2.trim();
		System.out.println("Length of message after trimming: " + newVal.length());
	
		//isEmpty() Method: true/ false
		System.out.println("Is message empty? " + message.isEmpty());
		
		//charAt(index): Remember count starts from 0
		System.out.println("Character at index 4: " + message.charAt(4)); //'e' in "welcome'
		
		//indexOf(String):
		System.out.println("Index of Java: " + message.indexOf("Java")); //18
	
		//There are two substring methods:
		//substring(beginIndex), substring(beginIndex, endIndex)
		//Find the beginning index of Selenium so it prints Selinium Cours with the spaces
		System.out.println("Substring Selenium: " + message.substring(message.indexOf("Selenium")));
	
		//substring(beginIndex, endIndex):
		System.out.println(message.subSequence(message.indexOf("Selenium"), message.indexOf("Course!")));
		
		System.out.println();
		System.out.println("--- Comparing between two strings ---");
		
		//equals(String) vs ==
		String str1 = "hello";
		String str2 = "hello";
		String str3 = new String ("hello");
		//When comparing two strings- equals(String) is reliable
		System.out.println("strl.equals(str2): " + str1.equals(str2)); //true
		System.out.println("strl.equals(str3): " + str1.equals(str3)); //true because the values are equally the same

		//Using == instead: it is unreliable due to string pool behavior
		System.out.println("strl == str2: " + str1 == str2); //gives false when it should be true
		
		
	}

}
