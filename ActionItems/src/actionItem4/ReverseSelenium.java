package actionItem4;

public class ReverseSelenium {

	public static void main(String[] args) {
		
		String input = "Selenium";
		 
        // convert String to character array
        // by using toCharArray
        char[] try1 = input.toCharArray();
 
        for (int i = try1.length - 1; i >= 0; i--)
            System.out.print(try1[i]);
        
	}
}