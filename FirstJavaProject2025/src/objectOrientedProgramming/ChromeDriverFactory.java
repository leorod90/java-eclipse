package objectOrientedProgramming;

public class ChromeDriverFactory extends WebDriverFactory {
	
	//Make a constructor:
	public ChromeDriverFactory( ) {
		super("Chrome"); 
	}

	@Override
	public void createDriver() {
		System.out.println("Creating " + browserName + " Webdriver.");
	}

}
