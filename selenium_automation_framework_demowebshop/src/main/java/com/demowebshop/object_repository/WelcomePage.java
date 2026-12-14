package com.demowebshop.object_repository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class WelcomePage {
	WebDriver driver;
	public WelcomePage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
		@FindBy(linkText="Log in")
		private WebElement LoginLink;
		@FindBy(linkText="rajeshwaritakkalaki@gmail.com")
		
		private WebElement  validUserEmailProfileLink;
		@FindBy(linkText="Register")
		
		private WebElement ResisterLink;
		public WebElement getResisterLink() {
			return ResisterLink;
		}
		public WebElement getValidUserEmailProfileLink() {
			return validUserEmailProfileLink;
		}
		private WebElement getLoginLink(){
			return this.LoginLink;
		
	}
		public void clickOnLoginLink() {
			LoginLink.click();
		}
		public void clickOnResisterLink() {
			ResisterLink.click();
		}
		
	
		
	}


