package objectOrientedProgramming;

public class TestWebDriver {

	public static void main(String[] args) {

		WebDriverFactory chrome = new ChromeDriverFactory();
		chrome.createDriver();
		chrome.quitDriver();
		
		System.out.println();
		
		WebDriverFactory firefox = new FirefoxDriverFactory();
		firefox.createDriver();
		firefox.quitDriver();
		
	}

}
