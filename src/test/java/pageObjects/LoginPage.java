package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage {
	WebDriver driver;
	
	//constructor
	public LoginPage(WebDriver driver) {
		super(driver);		
	}
	
	//locators
	@FindBy(xpath="//input[@id='input-email']")
	WebElement txt_email;
	
	@FindBy(xpath="//input[@id='input-password']")
	WebElement txt_password;
	
	@FindBy(xpath="//button[normalize-space()='Login']")
	WebElement button_Login;
	
	@FindBy(xpath="//a[normalize-space()='Register for an affiliate account']")
	WebElement link_registerForAffiliateAccount;
	
	@FindBy(xpath="//a[normalize-space()='Edit your affiliate information']")
	WebElement link_editAffiliateInfo;
	
	//actions
	public void setEmail(String email) {
		txt_email.sendKeys(email);
	}
	
	public void setPassword(String password) {
		txt_password.sendKeys(password);
	}
	
	public void clickLoginButton() {
		button_Login.click();
	}
	
	boolean noAffiliateYet(WebDriver driver) {
		return !driver.findElements(By.xpath("//a[normalize-space()='Register for an affiliate account']")).isEmpty();
	}
	
	public void openAffiliateLink(WebDriver driver) throws InterruptedException {		
		if(noAffiliateYet(driver)) {
			scrollIntoView(driver, link_registerForAffiliateAccount);
			link_registerForAffiliateAccount.click();
		} else {
			scrollIntoView(driver, link_editAffiliateInfo);
			link_editAffiliateInfo.click();
		}
	}

	
	public static void scrollIntoView(WebDriver driver, WebElement element) throws InterruptedException {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView(true);", element);
		Thread.sleep(1000);
	}

}
