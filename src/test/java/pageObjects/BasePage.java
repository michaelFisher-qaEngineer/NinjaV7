package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

public class BasePage {
	
	WebDriver driver;
	
	BasePage(WebDriver driver) {
		//the passed driver is assigned to the instance variable:
		this.driver = driver;
		
		//initiates the web elements defined in the class using
		//Selenium's pagefactory.
		//it tesll selenium to scan the current class('this') for
		//any @FindBy annotations & connect them to actual elements
		//on the page using the provided driver:
		PageFactory.initElements(driver, this);	
	}
	
}
