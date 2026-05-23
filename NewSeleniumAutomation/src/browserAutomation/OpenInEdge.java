package browserAutomation;

import org.openqa.selenium.edge.EdgeDriver;

public class OpenInEdge {

	public static void main(String[] args) {

		System.setProperty("webdriver.edge.driver", "C:\\New ProSmart Tools\\msedgedriver.exe");
		EdgeDriver driver = new EdgeDriver();
		driver.manage().window().maximize();
		driver.get("https://accounts.google.com/");		
	}

}
