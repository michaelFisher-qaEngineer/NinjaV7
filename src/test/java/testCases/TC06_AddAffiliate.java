package testCases;

import org.testng.annotations.Test;
import org.testng.Assert;

import java.io.FileReader;
import java.util.Properties;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import pageObjects.AccountPage;
import pageObjects.AffiliateInfoPage;
import pageObjects.HomePage;
import pageObjects.LoginPage;
import testBase.BaseTestClass;
import utilities.RetryAnalyzer;

public class TC06_AddAffiliate extends BaseTestClass {

    private static final Logger log = LogManager.getLogger(TC06_AddAffiliate.class);
    public Properties properties;

    // Helper: login
    void login() {
        log.debug("Logging in to the application.");
        HomePage hp = new HomePage(getDriver());
        hp.clickMyAccount();
        hp.clickLogin();

        LoginPage lp = new LoginPage(getDriver());
        lp.setEmail("michael.fisher.qaengineer@gmail.com");
        lp.setPassword("123321");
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

    // Helper: open Affiliate link
    void openAffiliateLink() throws InterruptedException {
        log.debug("Navigating to Affiliate Info page.");
        LoginPage lp = new LoginPage(getDriver());
        lp.openAffiliateLink(getDriver());
        log.info("Affiliate Info page opened successfully.");
    }

    @Test(groups = {"regression"}, retryAnalyzer = RetryAnalyzer.class)
    void enterAffiliateInfoAndVerify() {
        log.info("========== Starting test: enterAffiliateInfoAndVerify ==========");

        try {
            login();
            openAffiliateLink();

            AffiliateInfoPage ap = new AffiliateInfoPage(getDriver());

            log.debug("Loading affiliate info from config.properties.");
            FileReader file = new FileReader(".//src//test//resources//config.properties");
            properties = new Properties();
            properties.load(file);

            log.debug("Entering affiliate information.");
            ap.enterAffiliateCompany(properties.getProperty("affiliateCompany"));
            ap.enterWebsite(properties.getProperty("affiliateWebsite"));
            ap.enterTaxId(properties.getProperty("affiliateTaxid"));
            ap.clickPaymentMethod("check");
            ap.enterChequePayeeName(properties.getProperty("affiliatePayeeName"));
            ap.clickContinue(getDriver());

            log.debug("Verifying success alert is displayed.");
            try {
                Assert.assertTrue(ap.success_alert.isDisplayed());
                log.info("Affiliate information added successfully.");
            } catch (AssertionError ae) {
                log.error("Affiliate information submission failed.", ae);
                captureScreen("enterAffiliateInfoAndVerify");
                throw ae;
            }

        } catch (Exception e) {
            log.error("Unexpected exception in enterAffiliateInfoAndVerify.", e);
            captureScreen("enterAffiliateInfoAndVerify");
            throw new RuntimeException("Test failed due to exception.", e);
        } finally {
            log.info("========== Finished test: enterAffiliateInfoAndVerify ==========");
        }
    }
}
