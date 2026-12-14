package com.practice;

import org.testng.annotations.Test;

public class Priority {
	@Test(priority=1)
	void userResistration() {
		System.out.println("User resistration");
	}
	
	@Test(priority=2,enabled=false,dependsOnMethods="userResistration")
	void userLogin() {
		System.out.println("User login");
	}
	
	@Test(priority=3,enabled=true,dependsOnMethods="userResistration")
	void userOppointment() {
		System.out.println("User oppointment");
	}
	
	@Test(priority=4,dependsOnMethods="userResistration")
	void doctorAvailalability() {
		System.out.println("check whether the doctor is available ,and the timing");
	}
	
	@Test(priority=5,dependsOnMethods="userResistration")
	void reportGeneration() {
		System.out.println("Get the reports ");
	}
	
	@Test(priority=6,dependsOnMethods="userResistration")
	void billingProcess() {
		System.out.println("Pay the bill");
	}

}
