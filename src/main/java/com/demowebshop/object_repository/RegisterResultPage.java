package com.demowebshop.object_repository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RegisterResultPage {
public WebDriver driver ;
	
	public RegisterResultPage(WebDriver driver) 
	{
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(className = "//div[@class='result']")
	private WebElement fetchTextOfSuccessMsg ;

	public WebElement getFetchTextOfSuccessMsg() {
		return fetchTextOfSuccessMsg;
	}

	//business logic 
	public String fetchTextOfSuccessMassage() 
	{
		
		return fetchTextOfSuccessMsg.getText();
	}
}
