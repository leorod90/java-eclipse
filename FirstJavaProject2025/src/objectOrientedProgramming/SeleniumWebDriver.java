package objectOrientedProgramming;

public class SeleniumWebDriver extends AutomationTool { //Add unimplemented methods to fix error
	
	//Create a constructor:
	public SeleniumWebDriver() {
		super("Selenium WebDriver");
	}

	//This will appear automatically once you fix the error in line 3
	@Override
	public void executeTest(String testCaseName) { //will appear up to here
		
		System.out.println(toolName + " is executing UI Test: " + testCaseName + " on Chrome Browser.");	
		
	}
	
	//Adding a method:
	public void openBrowser(String browser) {
		System.out.println(toolName + " is opening " + browser + ".");
	}
	
}
