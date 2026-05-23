package test;

import org.testng.annotations.Test;

public class Day4 {

	@Test (enabled=false) //set attribute 'enabled' to false to not run the code
	public void homeRegistration() { 
		System.out.println("Home User Registration");
	}
	@Test (timeOut=5000) //this will wait for 5 seconds before it throws anything
	public void homeLogin() { 
		System.out.println("Home User Login");
	}
	
	@Test (groups= {"smoke"})
	public void homeLogout( ) {
		System.out.println("Home User Logout");
	}
	
	
	

}
