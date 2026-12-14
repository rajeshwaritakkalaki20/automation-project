package com.practice;

import org.testng.annotations.Test;

public class HelperAttribues {
	@Test(priority=1,enabled=false)
	void userResistration() {
		System.out.println("User resistration");
	}
	
	@Test(priority=2,alwaysRun=true,dependsOnMethods="userResistration")
	void userLogin() {
		System.out.println("User login");
	}
	
	@Test(priority=3,alwaysRun=true,dependsOnMethods="userResistration")
	void userOppointment() {
		System.out.println("User oppointment");
	}
	
	@Test(priority=4,alwaysRun=true,dependsOnMethods="userResistration")
	void doctorAvailalability() {
		System.out.println("check whether the doctor is available ,and the timing");
	}
	
	@Test(priority=5,alwaysRun=true,dependsOnMethods="userResistration")
	void reportGeneration() {
		System.out.println("Get the reports ");
	}
	
	@Test(priority=6,alwaysRun=true,dependsOnMethods="userResistration")
	void billingProcess() {
		System.out.println("Pay the bill");
	}
}

