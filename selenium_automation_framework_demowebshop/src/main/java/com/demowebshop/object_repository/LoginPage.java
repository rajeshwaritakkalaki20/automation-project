package com.demowebshop.object_repository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	WebDriver driver;
	public LoginPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	//Locate email
	@FindBy(id="Email")
	private WebElement emailTextField;
	//password
		@FindBy(id="Password")
		private WebElement passwordTextField;
		//Login Button
		@FindBy(css="[value='Log in']")
		private WebElement loginButton;
		
	public WebElement getEmailTextField() {
		return emailTextField;
	}
	public WebElement getPasswordTextField() {
		return passwordTextField;
	}
	public WebElement getLoginButton() {
		return loginButton;
	}
	

//Business logic
 public void loginAsValidUser(String validEmail,String validPassword) {
	 emailTextField.sendKeys(validEmail);
	 passwordTextField.sendKeys(validPassword);
	 loginButton.click();
	 
	 
	 
 }
	 
 }
	

	
	