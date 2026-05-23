package lesson14;

/**Assert helps us to verify and validate certain outcomes
* It helps identify if something is passing or failing
* All default asserts are hard asserts 
* In hard assertion, if one fails the execution gets out of the method and moves on */

import org.testng.Assert;
import org.testng.annotations.Test;

public class TestNG_Assert {
	
  @Test
  public void hardTest1() { 
	  Assert.assertEquals("This", "This"); //string actual, string expected, Pass
	  System.out.println("Test1 passes.");
  }
  @Test
  public void hardTest2() {
	  Assert.assertFalse(5 > 6); //Pass because we are looking for a false statement and this statement is false
	  System.out.println("Test2 passes.");
  }
  @Test
  public void hardTest3() {
	  Assert.assertTrue(5 > 6); //Fail, statment is not true and we are looking for true
	  System.out.println("Test3 fails."); //because the HARD assert failed this print command will not get executed
  }
  @Test
  public void hardTest4() {
	//Assert.assertEquals + ctrl space = can choose int, char, string, etc
	  Assert.assertEquals("TestNG", "TestNG", "TestNG is not good."); //String actual, expected, message
	  System.out.println("Test4 passes.");
  }
  
}

