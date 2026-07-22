package com.practice;

import org.testng.Reporter;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class LearningSoftAssert {

	@Test
	public void sampleSoftAssert() {
		String expectedTitle="Home Page";
		String ActualTitle="DashBoard";
		
		SoftAssert sa= new SoftAssert();
		sa.assertEquals(ActualTitle, expectedTitle);
		Reporter.log("pass", true);
		sa.assertAll();
	}
	
	@Test
	public void sampleSoftAssert1() {
		String expectedTitle="Home Page";
		String ActualTitle="DashBoard";
		
		SoftAssert sa= new SoftAssert();
		sa.assertTrue(ActualTitle.equals(expectedTitle));
		Reporter.log("pass", true);
		
		sa.assertAll();
	}
}
