package testExecutions;

import org.testng.annotations.Test;

public class TestClass3 {
	
	@Test
	public void test9() {
		System.out.println("Test 9 | " + Thread.currentThread().getId());
	}
	
	//If you don't want a method to run you can add the attribute 'enabled' and set it to false and it won't run
	@Test(enabled = false)
	public void test10() {
		System.out.println("Test 10 | " + Thread.currentThread().getId());
	}
	
	
	@Test
	public void test11() {
		System.out.println("Test 11 | " + Thread.currentThread().getId());
	}
	
	
	@Test
	public void test12() {
		System.out.println("Test 12 | " + Thread.currentThread().getId());
	}
	
	
}
