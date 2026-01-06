package testBase;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URI;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.Platform;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.safari.SafariDriver;

public class BaseTestClass {

	private static final Logger log = LogManager.getLogger(BaseTestClass.class);

	public static ThreadLocal<WebDriver> driver = new ThreadLocal<>();
	public Properties properties;

	public static WebDriver getDriver() {
		return driver.get();
	}

	@BeforeClass(groups = { "sanity", "regression", "datadriven", "login", "debug" })
	@Parameters({ "os", "browser" })
	public void openApp(String os, String browser) throws MalformedURLException {
		log.info("========== Starting Test Setup ==========");
		log.debug("OS: {}, Browser: {}", os, browser);

		try (FileReader file = new FileReader("./src/test/resources/config.properties")) {
			properties = new Properties();
			properties.load(file);
			log.debug("Config properties loaded successfully.");
		} catch (IOException e) {
			log.error("Failed to load config.properties file.", e);
			throw new RuntimeException("Could not load configuration, aborting tests.", e);
		}

		WebDriver localDriver = null;
		if (properties.getProperty("execution_env").equalsIgnoreCase("remote")) {
			DesiredCapabilities capabilities = new DesiredCapabilities();
			if (os.equalsIgnoreCase("windows")) {
				capabilities.setPlatform(Platform.WIN11);
			} else if (os.equalsIgnoreCase("mac")) {
				capabilities.setPlatform(Platform.MAC);
			} else {
				System.out.println("No matching OS, exiting.");
				return;
			}
			String gridUrl = "http://localhost:4444/wd/hub";
//        	String gridUrl = "http://192.168.0.153/wd/hub";
			switch (browser.toLowerCase()) {
			case "chrome":
				ChromeOptions chromeOptions = new ChromeOptions();
				localDriver = new RemoteWebDriver(URI.create(gridUrl).toURL(), chromeOptions.merge(capabilities));
				break;
			case "firefox":
				FirefoxOptions firefoxOptions = new FirefoxOptions();
				localDriver = new RemoteWebDriver(URI.create(gridUrl).toURL(), firefoxOptions.merge(capabilities));
				break;
			case "edge":
				EdgeOptions edgeOptions = new EdgeOptions();
				localDriver = new RemoteWebDriver(URI.create(gridUrl).toURL(), edgeOptions.merge(capabilities));
				break;

			}

		}
		if (properties.getProperty("execution_env").equalsIgnoreCase("local")) {

			try {
				switch (browser.toLowerCase()) {
				case "chrome":
					localDriver = new ChromeDriver();
					log.debug("ChromeDriver initialized.");
					break;
				case "firefox":
					localDriver = new FirefoxDriver();
					log.debug("FirefoxDriver initialized.");
					break;
				case "safari":
					localDriver = new SafariDriver();
					log.debug("SafariDriver initialized.");
					break;
				case "edge":
					localDriver = new EdgeDriver();
					log.debug("EdgeDriver initialized.");
					break;
				default:
					log.error("Invalid browser selection: {}. Exiting setup.", browser);
					throw new RuntimeException("Invalid browser selection: " + browser);
				}
			} catch (Exception e) {
				log.error("Exception during local browser setup", e);
				throw e;
			}

		}
		driver.set(localDriver);

		// Implicit wait
		getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
		log.debug("Implicit wait of 2 seconds set.");

		// Navigate to app URL
		String appUrl = properties.getProperty("appUrl");
		getDriver().get(appUrl);
		getDriver().manage().window().maximize();
		log.info("Application launched at URL: {}", appUrl);

		log.info("========== Test Setup Completed ==========");
	}

	@AfterClass(groups = { "sanity", "regression", "datadriven", "login", "debug" })
	public void closeApp() {
		log.info("========== Closing Browser ==========");
		try {
			if (getDriver() != null) {
				getDriver().quit();
				log.debug("Browser quit successfully.");
			}
		} catch (Exception e) {
			log.error("Error while quitting browser.", e);
		} finally {
			driver.remove();
			log.debug("ThreadLocal WebDriver removed.");
		}
		log.info("========== Browser Closed ==========");
	}

	public String captureScreen(String tname) {
		log.info("Capturing screenshot for test: {}", tname);
		String targetFilePath = "";
		try {
			String timeStamp = new SimpleDateFormat("yyyyMMddHHmmss").format(new Date());
			File sourceFile = ((TakesScreenshot) getDriver()).getScreenshotAs(OutputType.FILE);
			targetFilePath = System.getProperty("user.dir") + "/screenshots/" + tname + "_" + timeStamp + ".png";
			File targetFile = new File(targetFilePath);
			sourceFile.renameTo(targetFile);
			log.debug("Screenshot saved at: {}", targetFilePath);
		} catch (Exception e) {
			log.error("Failed to capture screenshot for test: {}", tname, e);
		}
		return targetFilePath;
	}
}
