package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AccountRegistrationPage extends BasePage {

	public AccountRegistrationPage(WebDriver driver) {
		super(driver);
	}	

	@FindBy(xpath="//input[@id='input-firstname']") WebElement txtFirstName;
	@FindBy(xpath="//input[@id='input-lastname']") WebElement txtLastName;
	@FindBy(xpath="//input[@id='input-email']") WebElement txtEmail;
	@FindBy(xpath="//input[@id='input-telephone']") WebElement txtTelephone;
	@FindBy(xpath="//input[@id='input-password']") WebElement txtPassword;
	@FindBy(xpath="//input[@id='input-confirm']") WebElement txtConfirmPassword;
	@FindBy(xpath="//label[@class='radio-inline' and text()='Yes']") WebElement radiobtn_newsLetter;
	@FindBy(xpath="//b[contains(text(), 'Privacy')]/following::input[1]") WebElement chkdPrivacyPolicy;
	@FindBy(xpath="//input[@value='Continue']") WebElement btn_continue;
	@FindBy(xpath="//h1[normalize-space()='Your Account Has Been Created!']") WebElement msgConfirmation;
	
	public void setFirstName(String fname) {
		txtFirstName.sendKeys(fname);
	}
	
	public void setLastName(String lname) {
		txtLastName.sendKeys(lname);
	}
	
	public void setEmail(String email) {
		txtEmail.sendKeys(email);
	}
	
	public void setTelephone(String telephone) {
		txtTelephone.sendKeys(telephone);
	}
	
	public void setPassword(String password) {
		txtPassword.sendKeys(password);
	}
	
	public void setConfirmPassword(String confirmpassword) {
		txtConfirmPassword.sendKeys(confirmpassword);
	}
	
	public void setPrivacyPolicy() {
		chkdPrivacyPolicy.click();
	}
	
	public void clickContinue() {
		btn_continue.click();
		
		/* Alternate Solutions
		btn_continue.submit();
		
		btn_continue.sendKeys(Keys.RETURN);
		Actions act = new Actions(driver);
		act.click(btn_continue).perform();
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].click",btn_continue); */
		
	}
	
	public String getConfirmationMessage() {
		try {
			return msgConfirmation.getText();
		}
		catch(Exception e) {
		return(e.getMessage());	
		}
	}
}
