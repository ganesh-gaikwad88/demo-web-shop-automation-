package com.practice;

import org.testng.annotations.Test;

public class LearningDependsOn1 {
	
	@Test(enabled = false)
	public void loginDemoWebShop() {
		System.out.println("code login as valid user");
	}
	@Test(dependsOnMethods = "loginDemoWebShop")
	public void addProductAndCheckout() {
		System.out.println("code add a product and checkout");
	}

}
