package com.demowebshop.object_repository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ShoppingCartPage {
	WebDriver driver ;
	public ShoppingCartPage(WebDriver driver ) {
		this.driver= driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(name = "removefromcart")
	private WebElement removeProduct;
	
	@FindBy(id = "termsofservice")
	private WebElement termsAndCondition;
	
	@FindBy(id = "checkout")
	private WebElement checkoutButton;
	public WebElement getRemoveProduct() {
		return removeProduct;
	}

	public WebElement getTermsAndCondition() {
		return termsAndCondition;
	}

	public WebElement getCheckoutButton() {
		return checkoutButton;
	}
	
	//business logic 
	public void clickOnCheckoutButton() 
	{
		termsAndCondition.click();
		checkoutButton.click();
    }
	
	
	@FindBy(className = "product-name")
	private WebElement fetchProductName ;
	
	public WebElement getFetchProductName() {
		return fetchProductName;
	}
	public String  tofetchProductname() {
		
		return fetchProductName.getText();
		
	}
	
	
	
}
