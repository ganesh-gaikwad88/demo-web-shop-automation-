package com.practice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import com.demowebshop.generic_utility.WebDriverUtility;

public class WebDriverLaunch {

	public static void main(String[] args) throws InterruptedException 
	{
		        WebDriver driver = new ChromeDriver();
                WebDriverUtility util = new WebDriverUtility();
                driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

                driver.manage().window().maximize();

                // ================= WINDOW / TAB HANDLING =================
                driver.get("https://demoqa.com/browser-windows");

//              Open new Tab using Webdriver utility class methods
                util.launchNewTab(driver);
                driver.get("https://www.google.com");
                System.out.println("New Tab Title: " + driver.getTitle());

                // Open new WINDOW
                util.launchNewWindow(driver);
                driver.get("https://www.hotstar.com");
                System.out.println("New Window Title: " + driver.getTitle());

                // Switch back to DemoQA window using title
                util.switchToWindow(driver, "DEMOQA");
                System.out.println("Switched Back Title: " + driver.getTitle());


                // ================= ALERT HANDLING =================
                driver.get("https://demoqa.com/alerts");

                // Simple Alert
                driver.findElement(By.id("alertButton")).click();
                System.out.println("Alert Text: " + util.getAlertText(driver));
                util.acceptAlert(driver);

                // Confirm Alert
                driver.findElement(By.id("confirmButton")).click();
                util.dismissAlert(driver);

                // Prompt Alert
                driver.findElement(By.id("promtButton")).click();
                util.sendTextToAlert(driver, "Ganesh");
                util.acceptAlert(driver);


                // ================= FRAME HANDLING =================
                driver.get("https://demoqa.com/frames");

                // Switch by index
                util.switchToFramecontrolByIndex(driver, 0);
                System.out.println("Frame Text (Index): " + driver.findElement(By.id("sampleHeading")).getText());

                // Back to main page
                util.switchToParentFrame(driver);

                // Switch by name/id (if available)
                util.switchToFramecontrolByIndex(driver, 1);
                System.out.println("Frame Text (Second Frame): " + driver.findElement(By.id("sampleHeading")).getText());

                // Go to main content
                util.switchToDefaultContent(driver);


                // ================= FINAL =================
                driver.quit();
                System.out.println("Execution Completed Successfully");
              
                driver.quit();
                }
        
	}
