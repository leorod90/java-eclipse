import org.testng.annotations.*;
import org.testng.annotations.Test;

public class AnnotationDemo {
	
	@BeforeSuite
	public void setupSuite() {
		System.out.println("Running SetupSuite.");
	}
	
	@AfterSuite
	public void tearDownSuite() {
		System.out.println("Running tearDownSuite.");
	}

	@BeforeTest
	public void setUpTest() {
		System.out.println("Running setupTest.");
	}
	
	@AfterTest
	public void tearDownTest() {
		System.out.println("Running tearDownTest.");
	}
	
	@BeforeClass
	public void setupClass() {
		System.out.println("Running setupClass.");
	}
	
	@AfterClass
	public void tearDownClass() {
		System.out.println("Running tearDownClass.");
	}
	
	@BeforeMethod
	public void setupMethod() {
		System.out.println("Running setupMethod.");
	}
	
	@AfterMethod
	public void tearDownMethod() {
		System.out.println("Running tearDownMethod.");
	}
	
	
	
	@Test
	public void test1() {
		System.out.println("Test1 is being executed.");
	}
	
	@Test
	public void test2() {
		System.out.println("Test2 is being executed.");
	}
	
	@Test
	public void test3() {
		System.out.println("Test3 is being executed.");
	}
}