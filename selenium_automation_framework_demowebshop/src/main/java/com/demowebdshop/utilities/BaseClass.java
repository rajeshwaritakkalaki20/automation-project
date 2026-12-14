package com.demowebdshop.utilities;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

public class BaseClass {
	@BeforeSuite
	public void configBeforeSuite() {
		System.out.println("Initializing Suite Execution");
	}
	
	@BeforeTest
	public void configBeforeTest() {
		System.out.println("Initializing Test Execution");
	}
	
	@BeforeClass
	public void configBeforeClass() {
		System.out.println("Initializing Test Class Execution");
	}
	
	@BeforeMethod
	public void configBeforeMethod() {
		System.out.println("Initializing Test  Method Execution");
	}
	
	@AfterMethod
	public void configAfterMethod() {
		System.out.println(" Terminating Test  Method Execution");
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


