package com.demowebshop.login;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

import java.io.IOException;


import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.demowebshop.generic_utility.BaseClass;
import com.demowebshop.object_repository.LoginPage;
import com.demowebshop.object_repository.MyAccountPage;
import com.demowebshop.object_repository.PasswordRecoveryPage;

@Listeners(com.demowebshop.generic_utility.ListnerImplementation.class)
public class LoginTest extends BaseClass{

	  @Test(groups = {"Regression","Smoke"})
		public void LoginAsValidUser() throws IOException 
	  {
	    LoginPage lp= new LoginPage(driver);
	    MyAccountPage mcp = new MyAccountPage(driver);
	    wu.maximizeBrowser(driver);
		wu.addGlobalWaitTopage(driver, 10);
//		Navigate to DemoWebShop 
		wu.openWebpage(driver, url);
//		click on login link
		hp.getLoginLink().click();
//		Enter valid email and password 
		lp.enterValidCredentialsAndLogin(email, password );
//		click on account link(email name link)
		hp.getMyAccountLink().click();
//		Verify if user is navigated to "My Account" page
		assertTrue(mcp.getPageHeader().isDisplayed());
         Reporter.log("The Login is Successfull", true);
//		click on Logout link
		hp.getLogOutLink().click();
//		verify if user navigated to home page.
		assertEquals( wu.fetchTitleofCurrentPage(driver),fu.fetchDataFromPropertyFile(expectedTitle) );
		Reporter.log("Test Case Status is : Pass", true);
		
		wu.quitTheCurrentBrowserWindow(driver);
		
	}
	  @Test(groups = "Smoke")
	  public void RecoverPassword() throws IOException {
		    LoginPage lp= new LoginPage(driver);
		    PasswordRecoveryPage pr= new PasswordRecoveryPage(driver);
			wu.maximizeBrowser(driver);
			wu.addGlobalWaitTopage(driver, 10);
			
//			Navigate to DemoWebShop 
			wu.openWebpage(driver, url);
			
//			click on login link
			hp.getLoginLink().click();
			lp.getForgotPasswordLink().click();
			pr.getEmailtextFieldOfPasswordRecovery().sendKeys(email);
			pr.getRecoverButton().click();
			
            pr.getRecoveryText();
            
            String expectedtxt ="Email with instructions has been sent to you.";
    		assertEquals(expectedtxt,pr.actualTextOfRecoveryPassword());
    			Reporter.log("Test Case is Sucessfully pass...", true);
            wu.quitTheCurrentBrowserWindow(driver);
			
			
	  }
}



