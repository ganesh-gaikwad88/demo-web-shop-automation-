package com.demowebshop.object_repository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.demowebshop.generic_utility.SelectHelper;

public class DekstopPage {
	public WebDriver driver;
	public DekstopPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}

	@FindBy(id = "products-orderby")
	private WebElement sortByDropDown ;
	
	@FindBy(id = "products-pagesize")
	private WebElement displayDropDown ;
	
	@FindBy(xpath = "//input[@value='Add to cart']")
	private WebElement buildYourOwnCoputersAddToCartButton;
	
	public WebElement getSortByDropDown() {
		return sortByDropDown;
	}

	public WebElement getDisplayDropDown() {
		return displayDropDown;
	}

	public WebElement getbuildYourOwnCoputersAddToCartButton() {
		return buildYourOwnCoputersAddToCartButton;
	}
	
	//business logic 
	public void selectAtoZOpption() {
		SelectHelper sh= new SelectHelper(sortByDropDown);
		sh.selectOptionFormDropDownByText("Name: A to Z");
		
	}
	public void select4PerOpption() 
	{
		SelectHelper sh= new SelectHelper(displayDropDown);
		sh.selectOptionFormDropDown("https://demowebshop.tricentis.com/desktops?orderby=5&pagesize=4");
	}
	public void buildYourOwnCoputersAddToCartButton () {
	 buildYourOwnCoputersAddToCartButton.click(); 
	}
	
	public void performBuildYourOwnCoputersAddToCartButton () 
	{
		SelectHelper sh= new SelectHelper(sortByDropDown);
		sh.selectOptionFormDropDownByText("Name: A to Z");
		
		SelectHelper sh2= new SelectHelper(displayDropDown);
		sh2.selectOptionFormDropDown("https://demowebshop.tricentis.com/desktops?orderby=5&pagesize=4");
		buildYourOwnCoputersAddToCartButton.click(); 
	}
}

