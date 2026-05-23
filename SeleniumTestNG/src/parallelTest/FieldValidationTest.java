package parallelTest;

import org.testng.Assert;
import org.testng.annotations.Test;

public class FieldValidationTest {

	@Test
	public void testLoginButton() {
		System.out.println("Login button is displayed");
	}
	@Test
	public void testLoginButtonEnabled() {
		System.out.println("Login button is enabled");
		Assert.fail(); //purposely failing
	}
	@Test
	public void testLoginButtonClickable() {
		System.out.println("Login button is clickable");
	}
	
	
}
