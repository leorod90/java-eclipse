package test;

import org.testng.annotations.Test;

public class Day1 {

	@Test (groups= {"smoke"})
	public void personalRegistration() { 
		System.out.println("Personal User Registration");
	//	Assert.fail(); --will forcefully fail
	}
	@Test (dependsOnMethods={"personalRegistration"})
	public void personalLogin() { 
		System.out.println("Personal User Login");
	}
	
	@Test
	public void personalLogout( ) {
		System.out.println("Personal User Logout");
	}
	
	
	

}
