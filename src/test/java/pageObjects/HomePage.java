package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage {
	WebDriver driver;

	//constructor
	public HomePage(WebDriver driver) {
		super(driver);		
	}
	

	//locators
	@FindBy(xpath="//span[normalize-space()='My Account']")
	WebElement link_myAccount;
	
	@FindBy(xpath="//a[normalize-space()='Login']")
	WebElement link_login;
	
	@FindBy(xpath="//a[normalize-space()='Logout']")
	WebElement link_logout;
	
	@FindBy(xpath="//img[@title='Your Store']")
	WebElement link_homePage;
	
	@FindBy(xpath="//a[normalize-space()='Laptops & Notebooks']")
	WebElement link_laptopsAndNotebooks;
	
	@FindBy(xpath="//a[normalize-space()='Show All Laptops & Notebooks']")
	WebElement link_showAll;
	
	
	//action methods:
	public void clickMyAccount() {
		link_myAccount.click();
	}
	
	public void clickLogin() {
		link_login.click();
	}
	
	public void clickLogut() {
		link_logout.click();
	}
	
	public void clickLaptopsAndNotebooks() {
		link_laptopsAndNotebooks.click();
	}
	
	public void clickShowAll() {
		link_showAll.click();
	}
	
	public boolean doesLogoutExist(WebDriver driver) {
		return !driver.findElements(By.xpath("//a[normalize-space()='Logout']")).isEmpty();
	}

}
