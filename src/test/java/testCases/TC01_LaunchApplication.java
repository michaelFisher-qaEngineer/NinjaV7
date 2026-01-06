package testCases;

import org.testng.annotations.Test;
import org.testng.Assert;

import testBase.BaseTestClass;

public class TC01_LaunchApplication extends BaseTestClass {

	@Test(groups= {"sanity", "regression"})
	void testLaunchApplication() {
		Assert.assertEquals(getDriver().getTitle(), "Your store of fun");
	}
}
