package objectOrientedProgramming;

public abstract class AutomationTool { //have to use the keyword abstract to make it one
	
	//Instance variable(s):
	String toolName;
	
	//Make a constructor:
	public AutomationTool(String toolName) {
		this.toolName = toolName;
	}

	//Declare an abstract method: An abstract method has no implementation, so no curly braces, end with semi colon
	public abstract void executeTest(String testCaseName);
	
	//Abstract class can have concrete methods:
	public void setUpEnvironment() {
		System.out.println("Setting test environment ....");
	}
	
	//Implementation:
	public void generateReport() {
		System.out.println(toolName + " : Generating test report.");
	}
	
	//View API Automation
}
