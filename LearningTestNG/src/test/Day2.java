package test;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Day2 {
	@Parameters("userName")
	@Test (groups="smoke")
	public void personalEndToEnd(String uName) {
		System.out.println("Personal end to end");
		System.out.println("User name is: " + uName);
	}
	
}
