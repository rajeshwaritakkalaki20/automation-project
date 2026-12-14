package com.demowebdshop.utilities;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Random;

public class JavaUtility {
	//Generate Random No
	public int getRandomNo() {
		Random random =new Random();
		return random.nextInt(999999);
	}
	//Create timestamp
	public String getTimeStamp() {
		return LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyymmddmmss"));
		
	}

}
