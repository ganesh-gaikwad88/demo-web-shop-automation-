package com.demowebshop.object_repository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	
	public WebDriver driver;
	public LoginPage(WebDriver driver) 
	{
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}

	@FindBy(id = "Email")
	private WebElement emailTextField;
	
	@FindBy(id = "Password")
	private WebElement passwordTextField;
	
	@FindBy(xpath = "//input[@value='Log in']")
	private WebElement loginButton;
	
	public WebElement getEmailTextField() {
		return emailTextField;
	}

	public WebElement getPassWordTextField() {
		return passwordTextField;
	}

	public WebElement getLoginButton() {
		return loginButton;
	}
	
	//Business logic 
	public void enterValidCredentialsAndLogin(String validEmail,String validPassword) {
		emailTextField.sendKeys(validEmail);
		passwordTextField.sendKeys(validPassword);
		loginButton.click();
	}
	
	@FindBy(linkText = "Forgot password?")
	private WebElement forgotPasswordLink;
	

	
	
	public WebElement getForgotPasswordLink() {
		return forgotPasswordLink;
	}

	
	//business logic 
	public void clickForgotPassword() {
		forgotPasswordLink.click();
	}
	
}
