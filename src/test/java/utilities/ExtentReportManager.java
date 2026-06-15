package utilities;


import java.awt.Desktop;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import testBase.BaseClass;

public class ExtentReportManager implements ITestListener{
	
	ExtentSparkReporter sparkReporter;
	ExtentReports extent;
	ThreadLocal<ExtentTest> extentTest = new ThreadLocal<>();
	
	String repName;
	
	public void onStart(ITestContext testContext) {
		String timeStamp = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new Date());
		
		/*
		SimpleDateFormat df = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss");
		Date dt = new Date();
		String currentdatetimestamp = df.format(dt);*/
		
		repName = "Test-Report" + timeStamp +".html";			
		sparkReporter = new ExtentSparkReporter(".\\reports\\" + repName);
		sparkReporter.config().setDocumentTitle("OpenCart Automation Report");
		sparkReporter.config().setReportName("OpenCart Functional Testing");
		sparkReporter.config().setTheme(Theme.DARK);
		
		extent = new ExtentReports();
		extent.attachReporter(sparkReporter);
		extent.setSystemInfo("Application", "OpenCart");
		extent.setSystemInfo("Module", "Admin");
		extent.setSystemInfo("Sub Module", "Customers");
		extent.setSystemInfo("User Name", System.getProperty("user.name"));
		extent.setSystemInfo("Environment", "QA");		
		
		String os = testContext.getCurrentXmlTest().getParameter("OS");
		extent.setSystemInfo("Operating System", os);
		
		String browser = testContext.getCurrentXmlTest().getParameter("Browser");
		extent.setSystemInfo("Browser", browser);
		
		List<String> includedGroups = testContext.getCurrentXmlTest().getIncludedGroups();
		if(!includedGroups.isEmpty()) {
			extent.setSystemInfo("Groups", includedGroups.toString());
		}
	}
	
	public void onTestSuccess(ITestResult result) {
		ExtentTest test = extent.createTest(result.getTestClass().getName());
		extentTest.set(test);
		extentTest.get().assignCategory(result.getMethod().getGroups()); //to display groups in report
		extentTest.get().log(Status.PASS, result.getName() + " got successfully executed");
		
	}
	
	public void onTestFailure(ITestResult result) {
		ExtentTest test = extent.createTest(result.getTestClass().getName());
		extentTest.set(test);
		extentTest.get().assignCategory(result.getMethod().getGroups());
		
		extentTest.get().log(Status.FAIL, result.getName() + " got failed");
		extentTest.get().log(Status.FAIL, result.getThrowable().getMessage());
		
		try {
			String imgPath = BaseClass.captureScreen(result.getName());
			test.addScreenCaptureFromPath(imgPath);
		} catch(Exception e1) {
			e1.printStackTrace();
		}
	}
	
	public void onTestSkipped(ITestResult result) {
		ExtentTest test = extent.createTest(result.getClass().getName());
		extentTest.set(test);
		extentTest.get().assignCategory(result.getMethod().getGroups());
		extentTest.get().log(Status.SKIP, result.getName() + " got skipped");
		extentTest.get().log(Status.INFO, result.getThrowable().getMessage());
	}
	public void onFinish(ITestContext context) {
		extent.flush();
		
		String pathOfExtentReport = System.getProperty("user.dir") + "\\reports\\" + repName;
		File extentReport = new File(pathOfExtentReport);
		
		try {
			Desktop.getDesktop().browse(extentReport.toURI());
		} catch(Exception e) {
			e.printStackTrace();
		}
		/*
		try {
		URL url = new URL("file://" + System.getProperty("user.dir")+"\\reports\\" + repName);
		
		//create email message
	  ImageHtmlEmail email = new ImageHtmlEmail();
		email.setDataSourceResolver(new DataSourceUrlResolver(url));
		email.setHostName("smtp.googleemail.com");
		email.setSmtpPort(465);
		email.setAuthenticator(new DefaultAuthenticator("gautamnaik124@gmail.com", "password"));
		email.setSSLOnConnect(true);
		email.setFrom("gautamnaik124@gmail.com");
		email.setSubject("Test Results");
		email.setMsg("Please find attached report...");
		email.addTo("gautamnaik1997@gmail.com");
		email.attach(url, "extent report", "please check report...");
		email.send();
	}
	catch(Exception e) {
		e.printStackTrace();	
	}
	*/
	}
}
