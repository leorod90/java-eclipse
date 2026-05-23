package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SwagLabsPage {
	WebDriver driver;
	
	public SwagLabsPage(WebDriver driver) { //Use constructor
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}	
	
	@FindBy(xpath = "//div[text()='Swag Labs']")
	WebElement pageTitle;
	
	public boolean pageTitleIsDisplayed() {
		return pageTitle.isDisplayed();
	}

}
