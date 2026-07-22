package com.demowebshop.generic_utility;

import java.io.IOException;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;

public class ListnerImplementation extends BaseClass implements ITestListener {

	@Override
	public void onTestStart(ITestResult result) {
	Reporter.log("Executing On Test Start",true );
	}	

	@Override
	public void onTestSuccess(ITestResult result) {
		Reporter.log("Executing on Test Success",true );
	}

	@Override
	public void onTestFailure(ITestResult result) {
		Reporter.log("Executing On Test Faliure",true );
		ScreenShotUtility su= new ScreenShotUtility();
		try {
			su.takeScreenShotOfWebPage(driver);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	

	@Override
	public void onTestSkipped(ITestResult result) {
		Reporter.log("Executing On Test Skipped ",true );
	}

	@Override
	public void onStart(ITestContext context) {
		Reporter.log("Executing On Start" ,true);
	}

	@Override
	public void onFinish(ITestContext context) {
		Reporter.log("Executing On Finish",true );
	}

}
