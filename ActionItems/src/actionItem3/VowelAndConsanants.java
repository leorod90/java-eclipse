package actionItem3;

public class VowelAndConsanants {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		findVowelConsonant('e');
		findVowelConsonant('G');
		findVowelConsonant('7');
	}

	public static void findVowelConsonant(char ch) {

		// check if alphabet
		if ((ch >= 'A' && ch <= 'Z') || (ch >= 'a' && ch <= 'z')) {
			if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
				System.out.println("Vowel");

			} else {
				System.out.println("Consonant");
			}
		} 
		//not alphabet
		else {
			System.out.println("Please input an English alphabet");
		}

	}

}
