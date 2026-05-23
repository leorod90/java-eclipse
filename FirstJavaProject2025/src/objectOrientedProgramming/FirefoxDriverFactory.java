package objectOrientedProgramming;

public class FirefoxDriverFactory extends WebDriverFactory {
	
	public FirefoxDriverFactory() {
		super("Firefox");
	}

	@Override
	public void createDriver() {
		System.out.println("Creating " + browserName + " Webdriver.");
	}

}
