package parallelTest;

import org.testng.ITestListener;
import org.testng.ITestResult;

public class Listener implements ITestListener { //import from testNG

	@Override
	public void onTestFailure(ITestResult result) {
		ITestListener.super.onTestFailure(result); //right click --source -- override/implement
		System.out.println("Capture screenshot " + result.getName());
	} 

	
}
