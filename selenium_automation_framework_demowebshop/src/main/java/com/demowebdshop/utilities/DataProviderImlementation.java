package com.demowebdshop.utilities;

import org.testng.annotations.DataProvider;

public class DataProviderImlementation {
	@DataProvider(name="ResisrtationData")
	public static Object[][] getResistrationData(){
		ExeclUtility eu=new ExeclUtility ();
		return eu.getMultipleDataSets("UserResistration");
	}

}
