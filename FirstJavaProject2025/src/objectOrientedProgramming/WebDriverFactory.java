package objectOrientedProgramming;

public abstract class WebDriverFactory {

	String browserName;
	
	public WebDriverFactory(String browserName) {
		this.browserName = browserName;
	}
	public abstract void createDriver();
		
	public void quitDriver() {
		System.out.println("Quitting the " + browserName + "driver.");
	}
	
}
