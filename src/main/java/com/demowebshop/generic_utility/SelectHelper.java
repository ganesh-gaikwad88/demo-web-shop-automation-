package com.demowebshop.generic_utility;

import java.util.List;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class SelectHelper {
	public Select sel;
	// constructor 
	public SelectHelper(WebElement DropDownElement) {
		this.sel= new Select(DropDownElement);
		
	}
	
//Selection Methods
	public void selectOptionFormDropDown(int indexNo)
	{
		sel.selectByIndex(indexNo);
	}
	
	public void selectOptionFormDropDown(String ValueAttribute)
	{
		sel.selectByValue(ValueAttribute);
	}
	
	public void selectOptionFormDropDownByText(String VisibleText)
	{
		sel.selectByVisibleText(VisibleText);
	}
	
	public void selectOptionFormDropDownByPartialText(String VisibleText)
	{
		sel.selectByContainsVisibleText(VisibleText);
	}
	//De-Selections Method 
	
	public void deselectOptionFormDropDown(int indexNo)
	{
		sel.deselectByIndex(indexNo);
	}
	
	public void deselectOptionFormDropDown(String ValueAttribute)
	{
		sel.deselectByValue(ValueAttribute);
	}
	
	public void deselectOptionFormDropDownByText(String VisibleText)
	{
		sel.deselectByVisibleText(VisibleText);
	}
	
	public void deselectOptionFormDropDownByPartialText(String VisibleText)
	{
		sel.deSelectByContainsVisibleText(VisibleText);
	}
	
	public void deselectAllOptions() 
	{
		sel.deselectAll();
	}
	
	//Fetch all Options 
	public void fetchAllOptionsinDropDown () 
	{
		List<WebElement> options = sel.getOptions();
		for(WebElement we:options) 
		{
			System.err.println(we.getText());
		}
	}
	
	public void fetchAllSelectedOptionsinDropDown () 
	{
		List<WebElement> options = sel.getAllSelectedOptions();
		for(WebElement we:options) 
		{
			System.err.println(we.getText());
		}
	}
	//multiple
	
	
}
