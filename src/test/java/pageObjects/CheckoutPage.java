package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

public class CheckoutPage extends BasePage {
	WebDriver driver;
	
	//constructor
	public CheckoutPage(WebDriver driver) {
		super(driver);
	}
	
	//locators
	@FindBy(xpath="//select[@id='input-shipping-address']")
	public
	WebElement shippingAddressDropdown;
	
	@FindBy(xpath="//button[@id='button-shipping-methods']")
	public
	WebElement shippingMethodsButton;
	
	@FindBy(xpath="//button[@id='button-shipping-method']")
	WebElement shippingMethodButton;
	
	@FindBy(xpath="//button[@id='button-payment-methods']")
	WebElement paymentMethodsButton;
	
	@FindBy(xpath="//button[@id='button-payment-method']")
	WebElement paymentMethodButton;
	
	@FindBy(xpath="//button[@id='button-confirm']")
	public
	WebElement confirmButton;
	
	@FindBy(xpath="//h1[normalize-space()='Your order has been placed!']")
	WebElement successMessage;
	
	
	//actions
	void clickShippingAddressDropdown() {
		shippingAddressDropdown.click();
	}
	
	public void selectAddressByIndex(int ind) {
		Select select = new Select(shippingAddressDropdown);
		select.selectByIndex(ind);
	}
	
	public void clickShippingMethodsButton() {
		shippingMethodsButton.click();
	}
	
	public void clickShippingMethodButton() {
		shippingMethodButton.click();
	}
	
	public void clickPaymentMethodsButton() {
		paymentMethodsButton.click();
	}
	
	public void clickPaymentMethodButton() {
		paymentMethodButton.click();
	}
	
	public void clickConfirmButton() {
		confirmButton.click();
	}

}
