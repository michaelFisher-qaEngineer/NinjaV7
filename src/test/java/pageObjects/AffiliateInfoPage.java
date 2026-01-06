package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AffiliateInfoPage extends BasePage {
	WebDriver driver;
	
	public AffiliateInfoPage(WebDriver driver) {
		super(driver);		
	}
	
	//locators
	@FindBy(xpath="//h1[normalize-space()='Your Affiliate Information']")
	WebElement yourAffiliateInfoBanner;
	
	@FindBy(xpath="//input[@id='input-company']")
	WebElement company_textbox;
	
	@FindBy(xpath="//input[@id='input-website']")
	WebElement website_textbox;
	
	@FindBy(xpath="//input[@id='input-tax']")
	WebElement taxId_textbox;
	
	@FindBy(xpath="//input[@id='input-payment-cheque']")
	WebElement paymentMethodCheque_radioBtn;
	
	@FindBy(xpath="//input[@id='input-payment-paypal']")
	WebElement paymentMethodPaypal_radioBtn;
	
	@FindBy(xpath="//input[@id='input-payment-bank']")
	WebElement paymentMethodBankTransfer_radioBtn;
	
	@FindBy(xpath="//input[@id='input-cheque']")
	WebElement chequePayeeName_textbox;
	
	@FindBy(xpath="//input[@id='input-agree']")
	WebElement agreeToDelivery_input;
	
	@FindBy(xpath="//button[normalize-space()='Continue']")
	WebElement continue_button;
	
	@FindBy(xpath="//div[@class='alert alert-success alert-dismissible']")
	public
	WebElement success_alert;
	
	//actions
	
	boolean noAgreeToDelivery(WebDriver driver) {
		return !driver.findElements(By.xpath("//input[@id='input-agree']")).isEmpty();
	}
	
	public void enterAffiliateCompany(String companyName) {
		company_textbox.clear();
		company_textbox.sendKeys(companyName);
	}
	
	public void enterWebsite(String website) {
		website_textbox.clear();
		website_textbox.sendKeys(website);
	}
	
	public void enterTaxId(String taxId) {
		taxId_textbox.clear();
		taxId_textbox.sendKeys(taxId);
	}
	
	public void clickPaymentMethod(String method) {
		switch(method.toLowerCase()) {
			case "check":
			case "cheque":
				paymentMethodCheque_radioBtn.click();
				break;
			case "paypal":
			case "pay pal":
				paymentMethodPaypal_radioBtn.click();
				break;
			case "bank transfer":
			case "bank":
			case "banktransfer":
				paymentMethodBankTransfer_radioBtn.click();
				break;
			default:
				System.out.println("Invalid payment method, exiting.");
				return;
		}
	}
	
	public void enterChequePayeeName(String name) {
		chequePayeeName_textbox.clear();
		chequePayeeName_textbox.sendKeys(name);
	}
	
	public void clickContinue(WebDriver driver) {
		if(noAgreeToDelivery(driver)) {
			agreeToDelivery_input.click();
		}
		continue_button.click();
	}

}
