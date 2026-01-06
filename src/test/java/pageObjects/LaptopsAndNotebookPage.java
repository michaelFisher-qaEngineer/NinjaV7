package pageObjects;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;

public class LaptopsAndNotebookPage extends BasePage {

	public LaptopsAndNotebookPage(WebDriver driver) {
		super(driver);		
	}
	
	//locators
	@FindBy(xpath="//a[normalize-space()='HP LP3065']")
	public
	WebElement hpLaptopToAdd;
	
	@FindBy(xpath="//input[@id='input-option-225']")
	WebElement deliveryDatePicker;
	
	@FindBy(xpath="//button[@id='button-cart']")
	WebElement addToCartButton;
	
	@FindBy(xpath="//div[@class='alert alert-success alert-dismissible']")
	public
	WebElement successAlert;
	
	@FindBy(xpath="//span[normalize-space()='Shopping Cart']")
	public
	WebElement shoppingCart;
	
	@FindBy(xpath="//a[@class='btn btn-primary']")
	public
	WebElement checkoutButton;
	
	@FindBy(xpath="//strong[normalize-space()='login page']")
	WebElement loginPage;
	
	@FindBy(xpath="/html/body/div/main/div[2]/div/div/div[4]/div[1]/div/div[2]/form/div/button[2]")
	public
	WebElement hpLaptopAddToWishlistButton;
	

	//actions
	public void clickLaptopToAdd() {
		hpLaptopToAdd.click();
	}
	
	public void setDeliveryDate() throws Exception {
		//set delivery date:
		LocalDate deliveryDate = LocalDate.now().plusDays(5);
		//format date:
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy");
		String date = deliveryDate.format(formatter);
		hpLaptopToAdd.click();
//		deliveryDatePicker.sendKeys(date);
//		above commented line doesn't work with FF, below works for all three:
		Actions actions = new Actions(driver);
		actions.click(hpLaptopToAdd).perform();
		Thread.sleep(500);
		actions.sendKeys(deliveryDatePicker, date);
	}
	
	public void clickAddToCart() {
		addToCartButton.click();
	}
	
	public void clickHpLaptopAddToWishlistButton() {
		hpLaptopAddToWishlistButton.click();
	}
	
	public WebElement getSuccessAlert() {
		return successAlert;
	}
	
	public void clickShopingCartelement() {
		shoppingCart.click();
	}
	
	public void clickCheckoutButton() {
		checkoutButton.click();
	}
	
	public void clickLoginPage() {
		loginPage.click();
	}
		
}
