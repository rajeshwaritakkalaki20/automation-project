package com.demowebshop.resister;
import java.io.IOException;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import com.demowebdshop.utilities.ExeclUtility;
import com.demowebdshop.utilities.JavaUtility;
import com.demowebdshop.utilities.ListenerImplementation;
import com.demowebshop.login.DataProviderImplementation;
import com.demowebshop.object_repository.RegisterPage;
import com.demowebshop.object_repository.RegisterResultPage;
import com.demowebshop.object_repository.WelcomePage;
import com.practice.SampleBaseClass;

@Listeners(ListenerImplementation.class)
public class RegisterTest extends SampleBaseClass {

	@Test(groups= {"smoke","regression"})
	public void registerUser() throws IOException {
	JavaUtility ju=new JavaUtility();
	
	
	
	
	//Read the data from a excel file
	ExeclUtility eu=new ExeclUtility();
	
	String gender=eu.readCellData("Sheet1",1,0);
	String firstName=eu.readCellData("Sheet1",1,1);
	String lastName=eu.readCellData("Sheet1",1,2);
	String emailA=eu.readCellData("Sheet1",1,3);
	String emailB=eu.readCellData("Sheet1",1,4);
	String password=eu.readCellData("Sheet1",1,5);
	
	
	WelcomePage wp=new WelcomePage(driver);
	RegisterPage rp=new RegisterPage(driver);
	RegisterResultPage rrp=new RegisterResultPage(driver);
	
	//click on register link
	wp.clickOnResisterLink();
	//enter registration details
	rp.resisterAsNewUser(gender, firstName, lastName, emailA, emailB, password);
	//Verify user is registered
	
	 Assert.assertTrue(rrp.getRegistrationSuccessMessage().isDisplayed());
   
     
     @Test(dataProvider="ResistrationData", dataProviderClass=DataProviderImplementation.class)
     
 	
 	WelcomePage wp=new WelcomePage(driver);
 	RegisterPage rp=new RegisterPage(driver);
 	RegisterResultPage rrp=new RegisterResultPage(driver);
 	
 	//click on register link
 	wp.clickOnResisterLink();
 	//enter registration details
 	rp.resisterAsNewUser(gender, firstName, lastName, emailA, emailB, password);
 	//Verify user is registered
 	
 	 Assert.assertTrue(rrp.getRegistrationSuccessMessage().isDisplayed());
     public void resisterMultipleNewUser(String )
 }
}
	
	
	

	
	

	

	


