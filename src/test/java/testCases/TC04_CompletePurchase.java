package testCases;

import org.testng.annotations.Test;
import org.testng.Assert;

import java.io.FileReader;
import java.util.Properties;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import pageObjects.CheckoutPage;
import pageObjects.ConfirmationPage;
import pageObjects.HomePage;
import pageObjects.LaptopsAndNotebookPage;
import pageObjects.LoginPage;
import testBase.BaseTestClass;
import utilities.NinjaUtils;
import utilities.RetryAnalyzer;

public class TC04_CompletePurchase extends BaseTestClass {

    private static final Logger log = LogManager.getLogger(TC04_CompletePurchase.class);
    public Properties properties;

    // Helper: open Laptops & Notebooks page
    void openLaptopsPage() {
        log.debug("Navigating to Laptops & Notebooks page.");
        HomePage hp = new HomePage(getDriver());
        hp.clickLaptopsAndNotebooks();
        hp.clickShowAll();
        log.info("Laptops & Notebooks page opened successfully.");
    }

    // Helper: add a laptop to cart
    void addToCart() throws Exception {
        log.debug("Adding laptop to cart.");
        LaptopsAndNotebookPage lp = new LaptopsAndNotebookPage(getDriver());
        NinjaUtils.scrollElementIntoView(getDriver(), lp.hpLaptopToAdd);
        lp.clickLaptopToAdd();
        lp.setDeliveryDate();
        Thread.sleep(500);
        lp.clickAddToCart();
        Thread.sleep(500);

        try {
            Assert.assertTrue(lp.getSuccessAlert().getText().contains("Success"));
            log.info("Laptop added to cart successfully.");
        } catch (AssertionError ae) {
            log.error("Failed to add laptop to cart.", ae);
            captureScreen("addToCart");
            throw ae;
        }
    }

    // Helper: open shopping cart and log in
    void openShoppingCartAndLogin() throws Exception {
        log.debug("Opening shopping cart and proceeding to login.");
        LaptopsAndNotebookPage laptopsPage = new LaptopsAndNotebookPage(getDriver());
        NinjaUtils.scrollElementIntoView(getDriver(), laptopsPage.shoppingCart);
        laptopsPage.clickShopingCartelement();
        NinjaUtils.scrollElementIntoView(getDriver(), laptopsPage.checkoutButton);
        laptopsPage.clickCheckoutButton();

        log.debug("Navigating to Login page.");
        laptopsPage.clickLoginPage();

        LoginPage login = new LoginPage(getDriver());
        FileReader file = new FileReader(".//src//test//resources//config.properties");
        properties = new Properties();
        properties.load(file);

        log.debug("Entering login credentials.");
        login.setEmail(properties.getProperty("loginEmail"));
        login.setPassword(properties.getProperty("loginPassword"));
        login.clickLoginButton();
        log.info("Logged in successfully.");
    }

    @Test(groups = {"sanity", "regression"}, retryAnalyzer = RetryAnalyzer.class)
    void testCompleteCheckout() {
        log.info("========== Starting test: testCompleteCheckout ==========");

        try {
            openLaptopsPage();
            addToCart();
            openShoppingCartAndLogin();

            CheckoutPage cp = new CheckoutPage(getDriver());
            log.debug("Selecting shipping address.");
            NinjaUtils.scrollElementIntoView(getDriver(), cp.shippingAddressDropdown);
            cp.selectAddressByIndex(1);

            log.debug("Selecting shipping method.");
            NinjaUtils.scrollElementIntoView(getDriver(), cp.shippingMethodsButton);
            cp.clickShippingMethodsButton();
            cp.clickShippingMethodButton();

            log.debug("Selecting payment method.");
            cp.clickPaymentMethodsButton();
            cp.clickPaymentMethodButton();

            log.debug("Confirming the order.");
            NinjaUtils.scrollElementIntoView(getDriver(), cp.confirmButton);
            cp.clickConfirmButton();

            ConfirmationPage conf = new ConfirmationPage(getDriver());
            try {
                Assert.assertTrue(conf.isOderConfirmationDisplayed());
                log.info("Order confirmation displayed successfully.");
            } catch (AssertionError ae) {
                log.error("Order confirmation not displayed.", ae);
                captureScreen("testCompleteCheckout");
                throw ae;
            }

        } catch (Exception e) {
            log.error("Unexpected exception in testCompleteCheckout.", e);
            captureScreen("testCompleteCheckout");
            throw new RuntimeException("testCompleteCheckout failed due to exception.", e);
        } finally {
            log.info("========== Finished test: testCompleteCheckout ==========");
        }
    }
}
