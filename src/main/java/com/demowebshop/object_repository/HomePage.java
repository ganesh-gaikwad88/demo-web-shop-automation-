package com.demowebshop.object_repository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


public class HomePage {
	
	public WebDriver driver;
	public HomePage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}

	@FindBy(linkText = "Log in")
	private WebElement LoginLink;
	
	@FindBy(xpath = "//div[@class='header-links']/..//a[@class='account']")
	private WebElement MyAccountLink;
	
	@FindBy(linkText = "Register")
	private WebElement registerLink;
	
	@FindBy(linkText = "Log out")
	private WebElement LogOutLink;
	
	
	public WebElement getLogOutLink() 
	{
		return LogOutLink;
	}
	
	public WebElement getRegisterLink() 
	{
		return registerLink;
	}
	
	public WebElement getLoginLink() 
	{
		return LoginLink;
	}
	
	public WebElement getMyAccountLink()
	{
		return MyAccountLink;
	}
	
	@FindBy(partialLinkText = "Computers")
	private WebElement computersLink;
	
	public WebElement getComputersLink() {
		return computersLink;
	}
	
	
	public void clickOnComputersLink() 
	{
		computersLink.click();
	}
	@FindBy(linkText = "Shopping cart")
	private WebElement shoppingCartlink;
	
	public WebElement getShoppingCartlink() {
		return shoppingCartlink;
	}
	//Business Logic 
	public void clickOnShoppingCartLink() {
		shoppingCartlink.click();
	}
	
}
