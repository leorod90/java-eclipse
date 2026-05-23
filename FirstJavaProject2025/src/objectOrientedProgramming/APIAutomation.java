package objectOrientedProgramming;

public class APIAutomation extends AutomationTool { //to fix error after making your constructor: Add unimplemented method
	
	//Make a constructor:
	public APIAutomation() {
		super("API Automation tool");
	}

	//Will auto generate after error in line 3 is fixed:
	@Override
	public void executeTest(String testCaseName) { //Auto generate up to here
		System.out.println(toolName + " is sending API request for: " + testCaseName + ".");
	}

	public void validateSchema() {
		System.out.println(toolName + ": Validating API response schema.");
	}
}
