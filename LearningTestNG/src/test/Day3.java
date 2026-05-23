package test;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Day3 {

	@Test
	public void carRegistration() { 
		System.out.println("Car User Registration");
	}
	@Parameters("passWord")
	@Test (groups="smoke")
	public void carLogin(String pass) { 
		System.out.println("Car User Login");
		System.out.println("The password is: " + pass);
	}
	
	@Test
	public void carLogout( ) {
		System.out.println("Car User Logout");
	}
	
	
	

}
