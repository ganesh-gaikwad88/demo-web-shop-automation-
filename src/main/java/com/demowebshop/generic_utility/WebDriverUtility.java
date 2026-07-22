package com.demowebshop.generic_utility;


import java.io.IOException;
import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.Alert;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WebDriverUtility {

	public void switchToChildWindowOrTab(WebDriver driver,String ChildWindowUrl) 
	{
		Set<String> AllWindowId = driver.getWindowHandles();
		for(String wi:AllWindowId) 
		{
			driver.switchTo().window(wi);
			if(driver.getCurrentUrl().contains(ChildWindowUrl))
			{
				break;
			}
        }
		
	}
	
	public void switchToChildWindowOrTab2(WebDriver driver,String pageTitle) 
	{
		Set<String> AllWindowId = driver.getWindowHandles();
		for(String wi:AllWindowId) 
		{
			driver.switchTo().window(wi);
			if(driver.getTitle().contains(pageTitle))
			{
				break;
			}
        }
	}
	
	//To launch  and Switch the Control to New Window
	
	public void launchNewWindow(WebDriver driver ) {
		driver.switchTo().newWindow(WindowType.WINDOW);
		
	}
	//To Launch and Switch the Control to New Tab
	public void launchNewTab(WebDriver driver ) {
		driver.switchTo().newWindow(WindowType.TAB);
		
	}
	// To Minimize the Browser 
	public void miniMizeBrowser(WebDriver driver) {
		driver.manage().window().minimize();
	}
	//To fullScreen the browser 
	public void fullScreenBrowser(WebDriver driver) 
	{
		driver.manage().window().fullscreen();
	}
	// To maximize the Browser 
		public void maximizeBrowser(WebDriver driver)
		{
			driver.manage().window().maximize();
		}
		
		//Getsize
		public Dimension getSized(WebDriver driver)
		{
			
			 return driver.manage().window().getSize();
			
	    }
		// setsize 
		public void setBrowserDimention(WebDriver driver ,int width ,int hieght) {
			
			driver.manage().window().setSize(new Dimension(width, hieght));
		}
		
		//getposition 
		public void fetchBrowserCordinates(WebDriver driver) {
			driver.manage().window().getPosition();
			
		}
		//setPosition
		public void setBrowserCordinates(WebDriver driver, int x, int y) {
			driver.manage().window().setPosition(new Point(x, y));
			
		}
		//Implicit Wait
		public void addGlobalWaitTopage(WebDriver driver,long sec) 
		{
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(sec));
		
		}
		//Explicite Wait
		public void waitForTheElementToBeVisble(WebDriver driver,long sec,WebElement element) {
			WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(sec));
			wait.until(ExpectedConditions.visibilityOf(element));
			
		}
		
	   public void waitForTheElementToBeClickable(WebDriver driver,long sec,WebElement element) {
	   WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(sec));
					wait.until(ExpectedConditions.elementToBeClickable(element));
					
				}

	   public void AcceptJavascriptpopup(WebDriver driver) 
	   {
	   driver.switchTo().alert().accept();
	   }
				
	   public void dismissJavascriptpopup(WebDriver driver) 
	   {
	   driver.switchTo().alert().dismiss();
	   }
				
	   public void addtextAndAcceptJavascriptpopup(WebDriver driver,String inputText) {
	   Alert alert = driver.switchTo().alert();
	   alert.sendKeys(inputText);
	   alert.accept();
				}
				public void addtextAndDismissJavascriptpopup(WebDriver driver,String inputText) {
					Alert alert = driver.switchTo().alert();
					alert.sendKeys(inputText);
					alert.dismiss();
				}
		
				public String fetchJavascriptpopupMassage(WebDriver driver) {
					return driver.switchTo().alert().getText();
					
				}
				
				 public void switchToFramecontrolByIndex(WebDriver driver, int index) {
				        driver.switchTo().frame(index);
				    }
				 
				
				    
				    public void switchToFrameByWebElement(WebDriver driver, String nameOrId) {
				        driver.switchTo().frame(nameOrId);
				    }
				    public void switchToFrameByNameOrId(WebDriver driver, WebElement element) {
				        driver.switchTo().frame(element);
				       
				    }
				    public void switchToParentFrame(WebDriver driver) {
				        driver.switchTo().parentFrame();
				    }
				    

				    public void switchToDefaultContent(WebDriver driver) {
				        driver.switchTo().defaultContent();
				    }
				    
				    //navigation
				    public void navigateToWebpage(WebDriver driver, String url) {
				    	driver.navigate().to(url);
				    }

				    public void navigateToForwordToWebpage(WebDriver driver) {
				    	driver.navigate().forward();
				    }
				    public void navigateToBackwordToWebpage(WebDriver driver) {
				    	driver.navigate().back();
				    }
				    public void navigateToRefreshToWebpage(WebDriver driver) {
				    	driver.navigate().refresh();
				    }
				    
				    //get 
				    public void openWebpage (WebDriver driver ,String url) {
				    	driver.get(url);
				    }
                   
				    //gettitle
				    public String fetchTitleofCurrentPage(WebDriver driver) {
				    	return driver.getTitle();
				    }

				    public String fetchURlofCurrentPage(WebDriver driver) {
				    	return driver.getCurrentUrl();
				    }
				    public void closeTheCurrentBrowserWindow (WebDriver driver ) {
				    	driver.close();
				    }
				    public void quitTheCurrentBrowserWindow (WebDriver driver ) {
				    	driver.quit();
				    }
				    
				    
				    public void verifyBrowser(WebDriver driver) throws IOException 
				    
				    {
				    	FileUtility file = new FileUtility();
				    	String browser =file.fetchDataFromPropertyFile("Browser");
					    
				    	 if (browser.contains("chrome"))
					      {
					          driver = new ChromeDriver();
					      } 
					      else if (browser.contains("firefox"))
					      {
					          driver = new FirefoxDriver();
					      } 
					      else if (browser.contains("edge")) 
					      {
					          driver = new EdgeDriver();
					      }
	}
				 // 🔹 Handling JavaScript Alert Popup
				    public void acceptAlert(WebDriver driver) {
				        Alert alert = driver.switchTo().alert();
				        alert.accept();
				    }

				    public void dismissAlert(WebDriver driver) {
				        Alert alert = driver.switchTo().alert();
				        alert.dismiss();
				    }

				    public String getAlertText(WebDriver driver) {
				        Alert alert = driver.switchTo().alert();
				        return alert.getText();
				    }

				    public void sendTextToAlert(WebDriver driver, String text) {
				        Alert alert = driver.switchTo().alert();
				        alert.sendKeys(text);
				    }
				 // 🔹 Switching to Window/Tab
				    public void switchToWindow(WebDriver driver, String partialTitle) {
				        Set<String> windowIds = driver.getWindowHandles();

				        for (String id : windowIds) {
				            driver.switchTo().window(id);
				            if (driver.getTitle().contains(partialTitle)) {
				                break;
				            }
				        }
				    }

				    // 🔹 Switching and Launching New Tab
				    public void openNewTab(WebDriver driver) {
				        driver.switchTo().newWindow(org.openqa.selenium.WindowType.TAB);
				    }

				    // 🔹 Switching and Launching New Window
				    public void openNewWindow(WebDriver driver) {
				        driver.switchTo().newWindow(org.openqa.selenium.WindowType.WINDOW);
				    }
}
