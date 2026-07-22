package com.practice;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.FindBys;
import org.openqa.selenium.support.PageFactory;

public class PracticeFindBys 
{
	WebDriver driver ;
	 
	public PracticeFindBys(WebDriver driver) 
	{
		this.driver = driver ;
		PageFactory.initElements(driver,this);
	}
	
	@FindBys({@FindBy(id="APjFqb"),@FindBy(xpath = "//textarea[@aria-label='Search']")})
	private WebElement SearchTextField;

	public WebElement getSearchTextField() {
		return SearchTextField;
	}
	
	@FindAll({@FindBy(id="APj"),@FindBy(xpath = "//textarea[@aria-label='Search']")})
	private WebElement searchText2field ;
	
	
	
	public WebElement getSearchText2field() {
		return searchText2field;
	}



	public static void main(String[] args) {
		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://www.google.com/");
		
		
		//write Selenium in search field 
		PracticeFindBys pfb= new PracticeFindBys(driver);
	    pfb.getSearchText2field().sendKeys("selenium");	
	}

}
