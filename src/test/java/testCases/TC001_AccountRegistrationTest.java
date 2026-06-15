package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;
import pageObjects.AccountRegistrationPage;
import pageObjects.HomePage;
import testBase.BaseClass;

public class TC001_AccountRegistrationTest extends BaseClass {
	
	@Test(groups= {"Regression", "Master"})
	public void verify_account_registration(){
		logger.info("*****  Starting TC001_AccountRegistrationTest  *****");
		
		try {
		HomePage hm= new HomePage(getDriver());
		logger.info("Clicked on MyAccount link");
		hm.clickMyAccount();
		logger.info("Clicked on Register link");
		hm.clickRegister();
		
		AccountRegistrationPage regpage = new AccountRegistrationPage(getDriver());
		
		logger.info("Providing customer details");
		regpage.setFirstName(randomString().toUpperCase());
		regpage.setLastName(randomString().toUpperCase());
		regpage.setEmail(randomString()+ "@gmail.com");
		regpage.setTelephone(randomNumber());
		
		String password = randomAlphaNumeric();
		regpage.setPassword(password);
		regpage.setConfirmPassword(password);
		regpage.setPrivacyPolicy();
		regpage.clickContinue();
		
		logger.info("Validating expected message");
		String confmsg = regpage.getConfirmationMessage();
		if(confmsg.equals("Your Account Has Been Created!")) {
			Assert.assertTrue(true);
		}
		else {
			logger.error("Expected: Your Account Has Been Created!");
			logger.error("Actual: " + confmsg);
			
			logger.debug("Current URL: " + getDriver().getCurrentUrl());
			logger.debug("Page Title: " + getDriver().getTitle());
			Assert.assertTrue(false);
			}
		}
		
		catch(Exception e) {
			logger.error("Test execution failed", e);
			Assert.fail();
		}
		finally {
		logger.info("*****  Ending TC001_AccountRegistrationTest  *****");
		}
	}
}
