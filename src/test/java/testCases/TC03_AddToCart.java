package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import pageObjects.HomePage;
import pageObjects.LaptopsAndNotebookPage;
import testBase.BaseTestClass;
import utilities.NinjaUtils;
import utilities.RetryAnalyzer;

public class TC03_AddToCart extends BaseTestClass {

    private static final Logger log = LogManager.getLogger(TC03_AddToCart.class);

    // Helper method to open Laptops & Notebooks page
    void openLaptopsPage() {
        log.debug("Navigating to Laptops & Notebooks page.");
        HomePage hp = new HomePage(getDriver());
        hp.clickLaptopsAndNotebooks();
        hp.clickShowAll();
        log.info("Laptops & Notebooks page opened successfully.");
    }

    @Test(groups = {"sanity", "regression"}, retryAnalyzer = RetryAnalyzer.class)
    void testAddToCart() {
        log.info("========== Starting test: testAddToCart ==========");

        try {
            openLaptopsPage();

            LaptopsAndNotebookPage lp = new LaptopsAndNotebookPage(getDriver());

            log.debug("Scrolling to laptop element to add to cart.");
            NinjaUtils.scrollElementIntoView(getDriver(), lp.hpLaptopToAdd);

            log.debug("Clicking on the laptop to add to cart.");
            lp.clickLaptopToAdd();

            log.debug("Setting delivery date.");
            lp.setDeliveryDate();

            log.debug("Clicking 'Add to Cart'.");
            lp.clickAddToCart();

            log.debug("Verifying success alert contains 'Success'.");
            Assert.assertTrue(lp.getSuccessAlert().getText().contains("Success"));
            log.info("Laptop added to cart successfully.");

        } catch (AssertionError ae) {
            log.error("Assertion failed in testAddToCart.", ae);
            captureScreen("testAddToCart");
            throw ae;
        } catch (Exception e) {
            log.error("Unexpected exception in testAddToCart.", e);
            captureScreen("testAddToCart");
            throw new RuntimeException("testAddToCart failed due to exception.", e);
        } finally {
            log.info("========== Finished test: testAddToCart ==========");
        }
    }
}
