package com.demowebshop.generic_utility;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class ActionsHelper {
	public Actions act ;
	//constructor
	public ActionsHelper(WebDriver driver)
	{
		this.act= new Actions(driver);
	}
	
	
	public void leftMouseClick(WebElement element) 
	{
		act.click(element).perform();
		
	}
	public void DoubleMouseClick(WebElement element) 
	{
		act.doubleClick(element).perform();
		
	}
	public void RightMouseClick(WebElement element) 
	{
		act.contextClick(element).perform();
		
	}
	public void ScrollToCordinates(WebElement element,int x,int y) 
	{
		act.scrollByAmount(x, y).perform();
		
	}
	public void ScrollToLocatedElement(WebElement element) 
	{
		act.scrollToElement(element).perform();
		
	}
	//mouse hover
	public void MouseHover(WebElement element) 
	{
		act.moveToElement(element).perform();
		
	}
	public void MouseHover(WebElement element ,int x,int y) 
	{
		act.moveToElement(element,x,y).perform();
		
	}
	public void MouseHoverOnElementWithPrecision(WebElement element,int x,int y) 
	{
		act.moveToElement(element,x,y).perform();
		
	}
	public void MouseHoverOnCordinates(int x,int y) 
	{
		act.moveByOffset(x,y).perform();
		
	}
	
	public void pressNavigationArrowDown(int numofTimesToPress)
	{
		for(int i=0;i<numofTimesToPress;i++) 
		{
			act.keyDown(Keys.ARROW_DOWN).keyUp(Keys.ARROW_DOWN).perform();
			
		}
	}
	public void pressEnterKey()
	{
		act.keyDown(Keys.ENTER).keyUp(Keys.ENTER).perform();
			
	}
	//Drag And Drop 
	public void DragElementAndDropOnElement(WebElement sourse,WebElement target) 
	{
		act.dragAndDrop(sourse, target).perform();
			
	}
	
	public void DragElementAndDropOnCordinates(WebElement sourse,int x,int y) 
	{
		act.dragAndDropBy(sourse,x,y).perform();
			
	}
	
}
