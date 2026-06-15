package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class MyAccountPage extends BasePage {
	
	public MyAccountPage(WebDriver driver) {
		super(driver);
	}
	
	@FindBy(xpath="//div[@id='content']/h2[1]") WebElement msgHeading;
	@FindBy(xpath="//a[@class='list-group-item'][normalize-space()='Logout']") WebElement lnkLogout;
	
	public boolean isMyAccountPageExists() {
		try {
		boolean msgStatus = msgHeading.isDisplayed();
		return msgStatus;
		}
		catch (Exception e) {
			return false;
		}
	}
	
	public void accountLogOut() {
		lnkLogout.click();
	}
}
