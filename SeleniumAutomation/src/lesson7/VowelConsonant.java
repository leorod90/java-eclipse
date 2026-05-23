package lesson7;

public class VowelConsonant {

	public static void main(String[] args) {
		
		findVowelConsonant('a'); //calling the method we've created below now in the main method
		findVowelConsonant('Z');
		findVowelConsonant('7');
	}

	public static void findVowelConsonant(char al) { //char is single quotes- al is our char variable
		if (al == 'a' || al == 'A' || al == 'e' || al == 'E' || al == 'i' || al == 'I' || al == 'o' || al == 'O' || al == 'u' || al == 'U') {
			System.out.println("Given alphabet >>" + al + "<< is a vowel.");
		} else if ((al >= 'a' && al <= 'z') || (al >= 'A' && al <= 'Z'))   {
			System.out.println("Given alphabet >>" + al + "<< is a consonant.");
		} else {
			System.out.println("Please input an English alphabet.");
		}
	}
}
