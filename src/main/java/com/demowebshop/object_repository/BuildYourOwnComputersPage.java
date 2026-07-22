package com.demowebshop.object_repository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class BuildYourOwnComputersPage {
	public WebDriver driver;
	public BuildYourOwnComputersPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}

	@FindBy(id = "product_attribute_72_3_20_58")
	private WebElement gb400redioButton ;
	
	@FindBy(id = "add-to-cart-button-72")
	private WebElement  addToCartBuildYourOwnComputer;


	public WebElement getGb400redioButton() {
		return gb400redioButton;
	}

	public WebElement getAddToCartBuildYourOwnComputer() {
		return addToCartBuildYourOwnComputer;
	}
	
	//business logic 
	public void clickOnAddToCartButton() {
		gb400redioButton.click();
		addToCartBuildYourOwnComputer.click();
		
	}
	
	

}
