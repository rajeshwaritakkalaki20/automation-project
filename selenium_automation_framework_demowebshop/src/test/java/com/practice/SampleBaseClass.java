package com.practice;

import java.io.FileNotFoundException;
import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;

import com.demowebdshop.utilities.FileUtility;
import com.demowebdshop.utilities.FrameworkConstants;
import com.demowebdshop.utilities.JavaUtility;
import com.demowebdshop.utilities.WaitUtility;
import com.demowebdshop.utilities.WebDriverUtility;

public class SampleBaseClass {
	public  static WebDriver driver;
	public  WaitUtility wdu;
	public WebDriverUtility wu;
	public String Browsername;
	public  String url;
	public String validUsername;
	public  String validPassword;
	

	
	@BeforeSuite
	public void configBeforeSuite() {
		System.out.println("Initializing Suite Execution");
	}
	
	@BeforeTest
	public void configBeforeTest() {
		System.out.println("Initializing Test Execution");
	}
	
	@BeforeClass(alwaysRun=true)
	public void configBeforeClass() throws FileNotFoundException, IOException {
		System.out.println("Initializing Test Class Execution");
		//Read common data
		 FileUtility fu = new FileUtility();
	     
		Browsername = fu.readKeyValue(
	                FrameworkConstants.propertiesFilePath, "browser");

	       url = fu.readKeyValue(
	                FrameworkConstants.propertiesFilePath, "applicationurl");

	        validUsername = fu.readKeyValue(
	                FrameworkConstants.propertiesFilePath, "email");

	         validPassword = fu.readKeyValue(
	                FrameworkConstants.propertiesFilePath, "password");

	}
	//@Parameters("browser")
	
	@BeforeMethod(alwaysRun=true)
	public void configBeforeMethod() {
		System.out.println("Initializing Test  Method Execution");
		
		 
	        if (Browsername.contains("chrome")) {
	            driver = new ChromeDriver();
	        }
	        else if (Browsername.contains("edge")) {
	            driver = new EdgeDriver();
	        }
	        else if (Browsername.contains("firefox")) {
	            driver = new FirefoxDriver();
	        }
	        wu = new WebDriverUtility(driver);
	        wu.maximizeTheBrowser();
	        wdu=new WaitUtility(driver);
	        wdu.globalWait(15);
	        wu.openApplication(url);
	}
	
	@AfterMethod(alwaysRun=true)
	public void configAfterMethod() {
		System.out.println(" Terminating Test  Method Execution");
		wu.quitBrowser();
	}
	
	@AfterClass
	public void configAfterClass() {
		System.out.println("Terminating Test class Execution");
	}
	
	@AfterTest
	public void configAfterTest() {
		System.out.println("Terminating Test Execution");
	}
	
	@AfterSuite
	public void configAfterSuite() {
		System.out.println("Terminating Suite Execution");
	}
	}
