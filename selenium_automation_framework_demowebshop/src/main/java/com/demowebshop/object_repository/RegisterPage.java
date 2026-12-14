package com.demowebshop.object_repository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.demowebdshop.utilities.JavaUtility;

public class RegisterPage {
	

	WebDriver driver;
	public RegisterPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	@FindBy(id = "gender-male")
	private WebElement maleRadioButton;
	
	@FindBy(id = "gender_female")
	private WebElement femaleRadioButton;
	
	@FindBy(id = "FirstName")
	private WebElement firstNameTextField;
	
	@FindBy(id = "LastName")
	private WebElement lastNameTextField;
	
	@FindBy(id = "Email")
	private WebElement emailTextField;
	
	@FindBy(id = "Password")
	private WebElement passwordTextField;
	
	@FindBy(id = "ConfirmPassword")
	private WebElement confirmPasswordTextField;
	
	@FindBy(id = "register-button")
	private WebElement registerButton;
	public WebDriver getDriver() {
		return driver;
	}

	public WebElement getMaleRadioButton() {
		return maleRadioButton;
	}

	public WebElement getFemaleRadioButton() {
		return femaleRadioButton;
	}

	public WebElement getFirstNameTextField() {
		return firstNameTextField;
	}

	public WebElement getLastNameTextField() {
		return lastNameTextField;
	}

	public WebElement getEmailTextField() {
		return emailTextField;
	}

	public WebElement getPasswordTextField() {
		return passwordTextField;
	}

	public WebElement getConfirmPasswordTextField() {
		return confirmPasswordTextField;
	}

	public WebElement getRegisterButton() {
		return registerButton;
	}
	
	

	//Business logic
	 public void resisterAsNewUser(String gender,String validFirstName,String validLastName,String emailA,String emailB,String validPassword) {
		 JavaUtility ju=new JavaUtility();
		 if(gender.contains("male")) {
			 maleRadioButton.click();
		 }
		 else {
			 femaleRadioButton.click();
			 
		 }
		 
		 firstNameTextField.sendKeys(validFirstName);
		 lastNameTextField.sendKeys(validLastName);
		 emailTextField.sendKeys(emailA+ju.getRandomNo()+emailB);
		 passwordTextField.sendKeys(validPassword);
		 confirmPasswordTextField.sendKeys(validPassword);
		 registerButton.click();
	
	
		
	}
}


