package com.practice;

import org.testng.annotations.Test;

public class LearninigTimeOut {
	//Time Duration Provided for execution is 1 second 
	@Test(timeOut = 1000)
	public void method () throws InterruptedException {
		//Waiting for 3 seconds 
		Thread.sleep(3000);
	}
//throws ThreadTimeoutException
}
