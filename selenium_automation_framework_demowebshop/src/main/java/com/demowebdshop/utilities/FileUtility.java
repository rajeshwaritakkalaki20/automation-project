package com.demowebdshop.utilities;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class FileUtility {
	public String readKeyValue(String FilePath,String key) throws FileNotFoundException, IOException {
		Properties property=new Properties();
		property.load(new FileInputStream(FilePath));
		return property.getProperty(key);
	}

}
