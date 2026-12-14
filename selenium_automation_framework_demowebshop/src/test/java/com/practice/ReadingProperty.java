package com.practice;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ReadingProperty {

	public static void main(String[] args) throws IOException {
		//converting the property file in java understandable format
		
		File file=new File("./src/test/resources/common_data/login.properties");
		//introducing the file to the input stream
		FileInputStream fis=new FileInputStream(file);
		//creat the object of a properties class to read the data
		
		Properties property=new Properties();
		//Load the input strem into the properties object
		property.load(fis);
		//Read the data using Keys
		String browserName=property.getProperty("browser");
		String url=property.getProperty("applicationurl");
		String validEmail=property.getProperty("email");
		String validPassword=property.getProperty("password");
		
		//Printing the data
		System.out.println("Browser name is:"+ browserName);
		System.out.println("Application url is:"+url);
		System.out.println("Valid email id is:"+ validEmail);
		System.out.println("Valid password is:"+ validPassword);
		
		

	}

}
