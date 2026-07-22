package com.demowebshop.object_repository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.demowebshop.generic_utility.JavaUtility;

public class RegisterPage 
{
	public WebDriver driver ;
	
	public RegisterPage(WebDriver driver) 
	{
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	@FindBy(id = "gender-female")
	private WebElement femaleRadioButton;
	
	public WebElement getFemaleRadioButton() {
		return femaleRadioButton;
	}
	@FindBy(id = "gender-male")
	private WebElement maleRadioButton;
	
	@FindBy(id = "FirstName")
	private WebElement firstNameTextfield;

	@FindBy(id ="LastName" )
	private WebElement lastNameTextField;

	@FindBy(id ="Email" )
	private WebElement emailTextField ;

	@FindBy(id = "Password")
	private WebElement passwordTextfield;

	@FindBy(id = "ConfirmPassword")
	private WebElement confirmPasswordTextField;

	public WebDriver getDriver() {
		return driver;
	}

	public WebElement getGender() {
		return maleRadioButton;
	}

	public WebElement getFirstNameTextField() {
		return firstNameTextfield;
	}

	public WebElement getLastNameTextField() {
		return lastNameTextField;
	}

	public WebElement getEmailTextField() {
		return emailTextField;
	}

	public WebElement getPasswordTextfield() {
		return passwordTextfield;
	}

	public WebElement getConfirmPasswordTextField() {
		return confirmPasswordTextField;
	}

	@FindBy(id = "register-button")
	private WebElement registerButton;

	public WebElement getRegisterButton() {
		return registerButton;
	}
	

	//business logic 
	public void registerAsNewUser(String firstName ,String lastName ,String EmailPart1,String EmailPart2, String password ) {
		JavaUtility ju = new JavaUtility();
		
		firstNameTextfield.sendKeys(firstName);
		lastNameTextField.sendKeys(lastName);
		emailTextField.sendKeys(EmailPart1+ju.getRandomNumber(999999)+EmailPart2);
		passwordTextfield.sendKeys(password);
		confirmPasswordTextField.sendKeys(password);
		registerButton.click();
		
	}
	
	public void registerAsNewUser(boolean isMale,String firstName ,String lastName ,String EmailPart1,String EmailPart2, String password ) {
		JavaUtility ju = new JavaUtility();
		
		
		if (isMale) {
			maleRadioButton.click();
			}
		else  {
			femaleRadioButton.click();
			}
		
		firstNameTextfield.sendKeys(firstName);
		lastNameTextField.sendKeys(lastName);
		emailTextField.sendKeys(EmailPart1+ju.getRandomNumber(999999)+EmailPart2);
		passwordTextfield.sendKeys(password);
		confirmPasswordTextField.sendKeys(password);
		registerButton.click();
		
	}
	

}

