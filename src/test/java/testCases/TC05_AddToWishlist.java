package testCases;

import org.testng.annotations.Test;
import org.testng.Assert;

import java.io.FileReader;
import java.util.Properties;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import pageObjects.AccountPage;
import pageObjects.HomePage;
import pageObjects.LaptopsAndNotebookPage;
import pageObjects.LoginPage;
import testBase.BaseTestClass;
import utilities.NinjaUtils;
import utilities.RetryAnalyzer;

public class TC05_AddToWishlist extends BaseTestClass {

    private static final Logger log = LogManager.getLogger(TC05_AddToWishlist.class);
    public Properties properties;

    // Helper: login
    void login() throws Exception {
        log.debug("Logging in to the application.");
        HomePage hp = new HomePage(getDriver());
        hp.clickMyAccount();
        hp.clickLogin();

        LoginPage lp = new LoginPage(getDriver());
        FileReader file = new FileReader(".//src//test//resources//config.properties");
        properties = new Properties();
        properties.load(file);

        log.debug("Entering credentials from config.properties.");
        lp.setEmail(properties.getProperty("loginEmail"));
        lp.setPassword(properties.getProperty("loginPassword"));
        lp.clickLoginButton();

        AccountPage ap = new AccountPage(getDriver());
        try {
            Assert.assertTrue(ap.confirmationText_MyAccount.isDisplayed());
            log.info("Login successful.");
        } catch (AssertionError ae) {
            log.error("Login failed.", ae);
            captureScreen("login");
            throw ae;
        }
    }

    // Helper: navigate to laptops page
    void openLaptopsPage() {
        log.debug("Navigating to Laptops & Notebooks page.");
        AccountPage ap = new AccountPage(getDriver());
        ap.clickOpenCartLogoToOpenHomePage();

        HomePage hp = new HomePage(getDriver());
        hp.clickLaptopsAndNotebooks();
        hp.clickShowAll();
        log.info("Laptops & Notebooks page opened successfully.");
    }

    @Test(groups = {"regression"}, retryAnalyzer = RetryAnalyzer.class)
    void testAddToWishlist() {
        log.info("========== Starting test: testAddToWishlist ==========");

        try {
            login();
            openLaptopsPage();

            LaptopsAndNotebookPage lp = new LaptopsAndNotebookPage(getDriver());

            log.debug("Scrolling to laptop element to add to wishlist.");
            NinjaUtils.scrollElementIntoView(getDriver(), lp.hpLaptopToAdd);
            NinjaUtils.scrollElementIntoView(getDriver(), lp.hpLaptopAddToWishlistButton);

            log.debug("Clicking 'Add to Wishlist' button.");
            lp.clickHpLaptopAddToWishlistButton();

            log.debug("Verifying success alert is displayed.");
            try {
                Assert.assertTrue(lp.successAlert.isDisplayed());
                log.info("Laptop successfully added to wishlist.");
            } catch (AssertionError ae) {
                log.error("Laptop not added to wishlist.", ae);
                captureScreen("testAddToWishlist");
                throw ae;
            }

        } catch (Exception e) {
            log.error("Unexpected exception in testAddToWishlist.", e);
            captureScreen("testAddToWishlist");
            throw new RuntimeException("testAddToWishlist failed due to exception.", e);
        } finally {
            log.info("========== Finished test: testAddToWishlist ==========");
        }
    }
}
