package parallelTest;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class SoftAndHardAssertTest {

	@Test
	public void testLoginButton() {
		System.out.println("Login button is displayed");
		SoftAssert softassert = new SoftAssert();
		String actualText = "google";
		String expectedText = "Google";
		softassert.assertEquals(actualText, expectedText);
		//Assert.assertEquals(actualText, expectedText); //Hard assert-will not print test passed
		System.out.println("Test Passed");
		softassert.assertAll();
	}
	
	@Test
	public void testLoginButtonEnabled() {
		System.out.println("Login button is enabled");
		Assert.fail(); 
		System.out.println("Login successful");
	}
	@Test
	public void testLoginButtonClickable() {
		System.out.println("Login button is clickable");
	}
	
	
}
