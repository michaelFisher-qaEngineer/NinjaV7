package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ConfirmationPage extends BasePage {
	WebDriver driver;
	public ConfirmationPage(WebDriver driver) {
		super(driver);
	}
	
	//locators
	@FindBy(xpath="//h1[normalize-space()='Your order has been placed!']")
	WebElement orderConfirmation;
	
	
	//actions
	public boolean isOderConfirmationDisplayed() {
		return orderConfirmation.isDisplayed();
	}
	
}
