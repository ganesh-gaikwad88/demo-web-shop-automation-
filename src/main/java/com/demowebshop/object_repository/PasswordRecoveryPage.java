package com.demowebshop.object_repository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PasswordRecoveryPage {
	public WebDriver driver;
    public PasswordRecoveryPage(WebDriver driver) 
	{
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
    
	@FindBy(id ="Email" )
	private WebElement emailtextFieldOfPasswordRecovery;

	@FindBy(xpath = "//input[@name='send-email']")
	private WebElement RecoverButton;
	
	public WebElement getEmailtextFieldOfPasswordRecovery() {
		return emailtextFieldOfPasswordRecovery;
	}

	public WebElement getRecoverButton() {
		return RecoverButton;
	}
	
	@FindBy(xpath = "//div[@class='result']")
	private WebElement recoveryText;
	
	public WebElement getRecoveryText() {
		return recoveryText;
	}
	
	
	//Business logic 
	public String actualTextOfRecoveryPassword() {
		 return recoveryText.getText();
	}
	
	
//  String pageSource =driver.getPageSource();
//	if (pageSource.contains("Email with instructions has been sent to you.")) {
//		System.out.println("test case passed");
//	}
//	else {
//		System.out.println("test case failed");
//	}
	

}
