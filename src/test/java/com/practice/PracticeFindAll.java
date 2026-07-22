package com.practice;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PracticeFindAll {
	static String orangeurl="https://opensource-demo.orangehrmlive.com/web/index.php/auth/login" ;
	static String swagurl= "https://www.saucedemo.com/";
	static String orangeun =" Admin";
	static String orangepw= " admin123" ;
	static String swagun= "standard_user";
	static String swagpw= "secret_sauce";
	
	WebDriver driver ;
	
	public PracticeFindAll(WebDriver driver) {
		this.driver= driver;
		PageFactory.initElements(driver,this);
	}
	
   @FindAll({@FindBy(name="username"),@FindBy(id="user-name")})
    private WebElement userName;
   
   @FindAll({@FindBy(name="password"),@FindBy(id="password")})
   private WebElement password;
   
   @FindAll({@FindBy(name="login-button"),@FindBy(css = "[type='submit']")})
   private WebElement loginButton;

   public WebElement getLoginButton() {
	return loginButton;
}

   public WebElement getUserName() {
	return userName;
   }

   public WebElement getPassword() {
	return password;
   }
   
   
   public static void main(String[] args) {
	   WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get(orangeurl);
		
		PracticeFindAll pfa= new PracticeFindAll(driver);
		pfa.getUserName().sendKeys(orangeun);
		pfa.getPassword().sendKeys(orangepw);
		pfa.getLoginButton().click();
}
  
}
