package testCases;

import org.testng.annotations.Test;
import org.testng.Assert;

import java.util.Properties;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import pageObjects.AccountPage;
import pageObjects.HomePage;
import pageObjects.LoginPage;
import testBase.BaseTestClass;
import utilities.DataProviders;
import utilities.RetryAnalyzer;

//@Listeners({utilities.TestListener.class}) // Optional, if you use listeners for reports
public class TC02_Login extends BaseTestClass {

    private static final Logger log = LogManager.getLogger(TC02_Login.class);
    public Properties properties;

    @Test(
        groups = {"sanity", "regression", "datadriven", "login"},
        dataProvider = "LoginData",
        dataProviderClass = DataProviders.class,
        retryAnalyzer = RetryAnalyzer.class
    )
    public void testLogin(String email, String password) {
        log.info("========== Starting test: testLogin for user '{}' ==========", email);

        try {
            HomePage hp = new HomePage(getDriver());
            log.debug("Clicking on My Account link.");
            hp.clickMyAccount();

            if (hp.doesLogoutExist(getDriver())) {
                log.debug("User already logged in. Logging out first.");
                hp.clickLogut();
                hp.clickMyAccount();
            }

            log.debug("Navigating to Login page.");
            hp.clickLogin();

            LoginPage lp = new LoginPage(getDriver());
            log.debug("Entering credentials: email='{}', password='{}'", email, "*****");
            lp.setEmail(email);
            lp.setPassword(password);
            lp.clickLoginButton();

            AccountPage ap = new AccountPage(getDriver());
            log.debug("Verifying that 'My Account' confirmation text is displayed.");
            Assert.assertTrue(ap.confirmationText_MyAccount.isDisplayed());
            log.info("Login successful for user '{}'.", email);

        } catch (AssertionError ae) {
            log.error("Assertion failed in testLogin for user '{}'.", email, ae);
            captureScreen("testLogin_" + email.replaceAll("@|\\.", "_"));
            throw ae;
        } catch (Exception e) {
            log.error("Unexpected exception in testLogin for user '{}'.", email, e);
            captureScreen("testLogin_" + email.replaceAll("@|\\.", "_"));
            throw new RuntimeException("TestLogin failed due to exception.", e);
        } finally {
            log.info("========== Finished test: testLogin for user '{}' ==========", email);
        }
    }
}
