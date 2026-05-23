package lesson9;

public class ReverseString {

	public static void main(String[] args) {
		
		//Question Number 3- Action Item 2/13

		String str = "ProSmart", revString = "";
		char ch; //capture the characters
		
		for (int i = 0; i < str.length(); i++) { //length of string is 8 because 8 letters, will make 8 loops
			ch = str.charAt(i); 
//			System.out.println(ch); 
			revString = ch + revString;
			System.out.println(revString);
		}
			System.out.println("the reverse string is: " + revString);
			
			
			//different method
			String s = "SELENIUM";
			String reverse = "";
			System.out.println("Given string is: " + s);
			int sLength= s.length();
			System.out.println("String length is: " + sLength + " characters");
//			System.out.println("The reverse string is going to be: ");
			
		for (int i = sLength - 1; i >= 0; i--) {
				reverse = reverse + s.charAt(i); 
			}
			System.out.println("The reverse string is: " + reverse);
	}
}
