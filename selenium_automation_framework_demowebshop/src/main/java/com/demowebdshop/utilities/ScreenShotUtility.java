package com.demowebdshop.utilities;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.io.FileHandler;

public class ScreenShotUtility {
	public static void takeScreenShotOfWebpage() {
		TakeScreenshot ts=(TakeScreenshot) BaseClass.driver;
		File src=getScreenshotAs(OutputType.FILE);
		File trg = new File(FrameworkConstants.failesScreenshotPath+testName+ju.getTimeStamp()+".png");
		FileHandler.copy(srg, trg);
	}

}
