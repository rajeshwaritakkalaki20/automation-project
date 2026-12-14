package com.practice;

import org.testng.annotations.Test;

public class TestClass2 extends BaseClass {
	@Test
	public void testMethod1() throws InterruptedException {
		driver.get("https://www.amazon.in/");
		System.out.println("Executing test method");
		Thread.sleep(3000);
	}
	

}



