package com.practice;

import org.testng.annotations.Test;

public class invocationCount {
	
	@Test(invocationCount=5)
	void testMethod() {
		System.out.println("Executing test methods");
	}

	@Test(timeOut=3000)
	void testMethod1() throws InterruptedException {
		System.out.println("Executing test methods1");
		Thread.sleep(4000);
	}
}
