package actionItem8;

public class WordCountString {

	public static void main(String[] args) {
		wordCount("Java is really fun.");
	}

	public static void wordCount(String input) {

		String[] words = input.split("\\s+");

		System.out.println("The number of words is: " + words.length);
	}
}
