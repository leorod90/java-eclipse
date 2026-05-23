package lesson14;
/** Soft assert does not stop the execution so even if it fails it will still 
 * run the print code after unlike hard assert.
 * Assert true passes when the condition is true
 * Assert false will pass when condition is false */

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class TestNG_AssertHardAndSoft {
	
  @Test
  public void hardTest1() { 
	  Assert.assertEquals("This", "This"); //Pass
	  System.out.println("Test1 passes.");
  }
  @Test
  public void hardTest2() {
	  Assert.assertFalse(5 > 6); //Pass = false statement
	  System.out.println("Test2 passes.");
  }
  @Test
  public void hardTest3() {
	  Assert.assertTrue(5 > 6); //Fail
	  System.out.println("Test3 fails."); 
  }
  @Test
  public void hardTest4() {
	  Assert.assertEquals("TestNG", "TestNG", "TestNG is not good."); //Pass
	  System.out.println("Test4 passes.");
  }
  @Test
  public void softTest1() {
	  SoftAssert soft = new SoftAssert(); //import soft assert
	  soft.assertTrue(5 > 6); //fail
	  System.out.println("We are in soft assert.");
  }
  
}

