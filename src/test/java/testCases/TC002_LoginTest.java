package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.BaseClass;

public class TC002_LoginTest extends BaseClass {
	
	@Test(groups= {"Sanity", "Master"})
	public void loginTest() {
		
		logger.info("*** Starting TC002_LoginTest ***");
		
		try {
		HomePage hm = new HomePage(getDriver());
		logger.info("Clicking My Accunt");
		hm.clickMyAccount();
		logger.info("Clicking Login Link");
		hm.clickLogin();
		
		logger.info("Providing login details");
		LoginPage lp = new LoginPage(getDriver());
		lp.setLoginEmail(p.getProperty("email"));
		lp.setLoginPassword(p.getProperty("password"));
		lp.loginBtn();
		
		MyAccountPage accpage = new MyAccountPage(getDriver());
		boolean targetPage=accpage.isMyAccountPageExists();
		if(targetPage == true) {
			logger.info("TestCase Passed");
			accpage.accountLogOut();
			Assert.assertTrue(true);
		}
		
		else {
			logger.error("Expected Status: true");
			logger.error("Actual text: "+targetPage);
			
			logger.debug("Current page url: "+getDriver().getCurrentUrl());
			logger.debug("Current Title: "+getDriver().getTitle());
			Assert.assertTrue(false);
		}
		}
		catch(Exception e) {
			logger.error("TestCase Execution Failed: ", e);
			Assert.fail(e.getMessage());
		}
		finally {
		logger.info("*** Ending TC002_LoginTest ***");
		}
	}

}
