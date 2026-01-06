package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AccountPage extends BasePage {
	WebDriver driver;
	
	//constructor
	public AccountPage(WebDriver driver) {
		super(driver);		
	}
	
	//locators
	@FindBy(xpath="//h1[normalize-space()='My Account']")
	public
	WebElement confirmationText_MyAccount;
	
	@FindBy(xpath="//img[@title='Your Store']")
	WebElement openCartIcon;
	
	@FindBy(xpath="//a[@class='list-group-item'][normalize-space()='Logout']")
	WebElement logoutIcon;
	
	//actions
	WebElement getMyAccountConfirmation() {
		return confirmationText_MyAccount;
	}
	
	public void clickOpenCartLogoToOpenHomePage() {
		openCartIcon.click();
	}
	
	public void clickLogoutIcon() {
		logoutIcon.click();
	}

}
