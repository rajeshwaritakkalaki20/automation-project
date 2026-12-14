package com.demowebshop.login;
import java.io.IOException;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import com.demowebdshop.utilities.JavaUtility;
import com.demowebdshop.utilities.ListenerImplementation;
import com.demowebshop.object_repository.LoginPage;
import com.demowebshop.object_repository.WelcomePage;
import com.practice.SampleBaseClass;

@Listeners(ListenerImplementation.class)


public class LoginTest extends SampleBaseClass {

   @Test(groups={"smoke"})
	   public void resisterUser() throws IOException {
		    
        JavaUtility ju = new JavaUtility();

       WelcomePage wp = new WelcomePage(driver);
        LoginPage lp = new LoginPage(driver);

        // Click on Login link
        wp.clickOnLoginLink();

        // Login with valid credentials
        lp.loginAsValidUser(validUsername, validPassword);

        // Verify successful login
        Assert.assertTrue(wp.getValidUserEmailProfileLink().isDisplayed());
        Reporter.log("Test Case Pass",true);
        }
  
}