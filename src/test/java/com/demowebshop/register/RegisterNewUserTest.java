package com.demowebshop.register;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.demowebshop.generic_utility.BaseClass;
import com.demowebshop.generic_utility.ExcelUtility;
import com.demowebshop.object_repository.RegisterPage;
import com.demowebshop.object_repository.RegisterResultPage;

@Listeners(com.demowebshop.generic_utility.ListnerImplementation.class)
public class RegisterNewUserTest extends BaseClass{
	@Test(groups = {"Regression","System"})
	public void NewUserRegistration() throws EncryptedDocumentException, IOException {
		
		
		        // Reading the test data from excel file
		      ExcelUtility excel = new ExcelUtility();
		      String fN = excel.fetchDataFromSingleCellExcelFile("UserData", 4, 0);
		      String lN = excel.fetchDataFromSingleCellExcelFile("UserData", 4, 1);
		      String EmailPart1=excel.fetchDataFromSingleCellExcelFile("UserData",4, 3);
		      String EmailPart2=excel.fetchDataFromSingleCellExcelFile("UserData",4, 4);
		      String password =excel.fetchDataFromSingleCellExcelFile("UserData", 4, 5);
		      
		      RegisterPage rp = new RegisterPage(driver);
		      RegisterResultPage rrp= new RegisterResultPage(driver);
		      
		      wu.maximizeBrowser(driver);
		      wu.addGlobalWaitTopage(driver, 10);
		      
		        // Navigate to application
		      wu.openWebpage(driver, url);
		     
		        // Click on register link
		      hp.getRegisterLink().click();

		      // Entering details
		    
               // Fill form
		      rp.registerAsNewUser(true, fN, lN, EmailPart1, EmailPart2, password);
               // Submit
		      
		      Assert.assertEquals(rrp.fetchTextOfSuccessMassage(),"Your registration completed");
		      
		        	Reporter.log("Test case is : pass...", true);
		        	
		       hp.getLogOutLink().click();
		       wu.quitTheCurrentBrowserWindow(driver);
		    }
	
	

	}

//String ExpectedTitle= wu.fetchTitleofCurrentPage(driver);

//if(driver.getTitle().equals(ExpectedTitle))
//{
//	Reporter.log("Test case is : pass...", true);
//}
//else
//{
//	System.out.println("Test case is : failed...");
//}




