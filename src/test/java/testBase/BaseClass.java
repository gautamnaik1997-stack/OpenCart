package testBase;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.apache.commons.lang3.RandomStringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Platform;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

public class BaseClass {

	private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();	//in order to successfully execute extent report utility static is added
	public Logger logger;
	public Properties p;
	
	public static WebDriver getDriver() {
		return driver.get();
	}
	
	@Parameters({"OS", "Browser"})
	@BeforeClass(alwaysRun = true)
	public void setup(String os, String br) throws IOException {
		
		//Loading config.properties file
		FileReader filepath = new FileReader(System.getProperty("user.dir") + "\\src\\test\\resources\\config.properties");
		p=new Properties();
		p.load(filepath);
		
		logger = LogManager.getLogger(this.getClass());
		
		if(p.getProperty("Execution_Environment").equalsIgnoreCase("remote")) {
			String huburl = "http://localhost:4444/wd/hub";
			
			DesiredCapabilities capabilities = new DesiredCapabilities();
			
			//OS
			switch(os) {
			case "Windows": capabilities.setPlatform(Platform.WIN11);break;
			case "Mac": capabilities.setPlatform(Platform.MAC);break;
			case "Linux": capabilities.setPlatform(Platform.LINUX);break;
			default: System.out.println("No Matching OS...");return;
			}
			//browser
			switch(br) {
			case "Chrome": capabilities.setBrowserName("chrome");break;
			case "Edge": capabilities.setBrowserName("MicrosoftEdge");break;
			case "Firefox": capabilities.setBrowserName("firefox");break;
			default: System.out.println("No Matching Browser...");return;
			
		}
			 driver.set(new RemoteWebDriver(new URL(huburl), capabilities));
		}
		
		if(p.getProperty("Execution_Environment").equalsIgnoreCase("local")) {
			switch(br) {
			case "Chrome":  driver.set(new ChromeDriver());break;
			case "Edge":  driver.set(new EdgeDriver());break;
			case "Firefox": driver.set(new FirefoxDriver());break;
			default: System.out.println("invalid browser");return;
			}	
		}
		getDriver().manage().deleteAllCookies();
		getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		getDriver().get(p.getProperty("appURL"));	//reading url from properties file
		getDriver().manage().window().maximize();
	}
	
	@AfterClass(alwaysRun = true)
	public void teardown() {		
		getDriver().quit();
		driver.remove();
	}
	
	public String randomString(){
		String generatedString = RandomStringUtils.randomAlphabetic(5);
		return generatedString;
	}
	
	public String randomNumber() {
		String generatedRandomNum =  RandomStringUtils.randomNumeric(10);
		return generatedRandomNum;
	}
	
	public String randomAlphaNumeric() {
		String generatedString = RandomStringUtils.randomAlphabetic(5);
		String generatedRandomNum =  RandomStringUtils.randomNumeric(10);
		return generatedString.concat(generatedRandomNum);
		//return (generatedString + "@" +generatedRandomNum);
	}
	
	public static String captureScreen(String tname) throws IOException {
		
		String timeStamp = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new Date());
		TakesScreenshot ts = (TakesScreenshot) getDriver();
		File sourceFile = ts.getScreenshotAs(OutputType.FILE);
		String TargetPath = System.getProperty("user.dir") + "//screenshots//" + tname + "_" + timeStamp + ".png";
		File TargetFile = new File(TargetPath);
		//sourceFile.renameTo(TargetFile);
		FileUtils.copyFile(sourceFile, TargetFile);
		return TargetPath;
	}
	
}
