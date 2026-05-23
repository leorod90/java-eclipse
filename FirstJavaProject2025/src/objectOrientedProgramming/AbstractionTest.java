package objectOrientedProgramming;

public class AbstractionTest {

	public static void main(String[] args) {
		
		//Example of Abstraction:
		System.out.println("----- Testing Abstraction -----");
		
		//In an abrstract class you cannot extentiate- it will throw a compilation error
//		AutomationTool tool1 = new AutomationTool(); //compilation error
		
		//Polymorphic referencing: where selenium web driver is a child class of Automation Tools
		//We are creating an object of the child class 
		AutomationTool selenium = new SeleniumWebDriver();
		
		//Use the reference variable 'selenium'
		selenium.setUpEnvironment(); //calling concrete method from abstract class
		selenium.executeTest("Login Test"); //calls overridden abstract method
		selenium.generateReport(); //calling concrete method from abstract class
		
		System.out.println(" ------------ ");
		
		AutomationTool apiTool = new APIAutomation();
		apiTool.setUpEnvironment();
		apiTool.executeTest("User Creation API");
		apiTool.generateReport();
		
		
	}

}
