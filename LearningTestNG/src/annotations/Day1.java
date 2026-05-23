package annotations;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Day1 {
	@BeforeMethod
	public void userLogin() {
		System.out.println("I am before method");
	}
	
	@AfterMethod
	public void userLogOut() {
		System.out.println("I am after method");
	}
	
	@BeforeSuite
	public void beforeSuiteMethod() {
		System.out.println("I am before suite");
	}
	
	@BeforeTest 
	public void setUp() {
		System.out.println("I am before test - setUp");
	}
	
	@BeforeClass
	public void beforeClass() {
		System.out.println("I am before class");
	}
	
	@AfterClass
	public void afterClass() {
		System.out.println("I am after class");
	}

	@Test (priority=1)
	public void personalRegistration() { 
		System.out.println("Personal User Registration");
	}
	@Test (priority=2)
	public void personalLogin() { 
		System.out.println("Personal User Login");
	}
	
	@AfterSuite
	public void afterSuiteMethod() {
		System.out.println("I am after suite");
	}
	
	@Test (priority=3)
	public void personalLogout( ) {
		System.out.println("Personal User Logout");
	}
	
	@AfterTest
	public void teardown() {
		System.out.println("I am after test - tearDown");
	}

}
