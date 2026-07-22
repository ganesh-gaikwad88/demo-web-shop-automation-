package com.demowebshop.computers;

import static org.testng.Assert.assertEquals;

import java.io.IOException;

import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.demowebshop.generic_utility.BaseClass;
import com.demowebshop.object_repository.BuildYourOwnComputersPage;
import com.demowebshop.object_repository.ComputersPage;
import com.demowebshop.object_repository.DekstopPage;
import com.demowebshop.object_repository.ShoppingCartPage;

@Listeners(com.demowebshop.generic_utility.ListnerImplementation.class)
public class DekstopTest extends BaseClass {
	
    @Test (groups = {"Regression","Smoke","System"})
	public void addProductToCart() throws IOException {
		
	   ComputersPage cp = new ComputersPage(driver);
	   
		wu.maximizeBrowser(driver);
		wu.addGlobalWaitTopage(driver, 10);
		wu.openWebpage(driver, url);
		hp.clickOnComputersLink();		
		cp.clickOnDekstopsLink();
		
		DekstopPage dp= new DekstopPage(driver);
		dp.selectAtoZOpption();
		dp.select4PerOpption();
		dp.performBuildYourOwnCoputersAddToCartButton();
		
		BuildYourOwnComputersPage byc= new BuildYourOwnComputersPage(driver);
		wu.waitForTheElementToBeClickable(driver, 10, byc.getGb400redioButton());
		byc.clickOnAddToCartButton();
		
		ShoppingCartPage sc= new ShoppingCartPage(driver);
		
		hp.clickOnShoppingCartLink();
		// verify 
				String actualProductName= "Build your own computer";
				ShoppingCartPage sp= new ShoppingCartPage(driver);
				
				assertEquals(actualProductName,sp.tofetchProductname()) ;
				Reporter.log("Product is Added Succesfully",true);	
		sc.clickOnCheckoutButton();
		
	} 
	
	
    
	
}
