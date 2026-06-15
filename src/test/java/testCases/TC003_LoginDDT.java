package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.BaseClass;
import utilities.DataProviders;

@Test (dataProvider="LoginData", dataProviderClass=DataProviders.class, groups= {"DataDriven"})

public class TC003_LoginDDT extends BaseClass {
	public void Verify_loginDDT(String email, String password, String expectedres) {
	
	logger.info("*** Starting TC002_LoginTest ***");
	try {
	HomePage hm = new HomePage(getDriver());
	logger.info("Clicking My Accunt");
	hm.clickMyAccount();
	logger.info("Clicking Login Link");
	hm.clickLogin();
	
	logger.info("Providing login details");
	LoginPage lp = new LoginPage(getDriver());
	lp.setLoginEmail(email);
	lp.setLoginPassword(password);
	lp.loginBtn();
	
	MyAccountPage accpage = new MyAccountPage(getDriver());
	boolean targetPage=accpage.isMyAccountPageExists();
	
	/* Data is valid - login success - test pass - logout
	 * Data is valid - login failed - test fail
	 * 
	 * Data is invalid - login success - test fail - logout
	 * Data is invalid - login failed - test fail
	 */
	
	if(expectedres.equalsIgnoreCase("valid")) {
		if(targetPage==true) {
			accpage.accountLogOut();
			Assert.assertTrue(true);
		}
		else {
			Assert.assertTrue(false);
		}
	}
	
	else if (expectedres.equalsIgnoreCase("invalid")) {
		if(targetPage==true) {
			accpage.accountLogOut();
			Assert.assertTrue(false);
		}
		else {
			Assert.assertTrue(true);
		}
	}
	}
	catch (Exception e) {
		logger.error("Test Execution Failed: "+e);
		Assert.fail();
	}
	finally {
		logger.info("***Ending TC002_LoginTest***");
	}
	}
}
