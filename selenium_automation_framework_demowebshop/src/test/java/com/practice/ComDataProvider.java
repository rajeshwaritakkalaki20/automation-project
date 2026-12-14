package com.practice;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class ComDataProvider {
	@DataProvider (name="Students")
	Object[][] getData(){
		Object[][] data =new Object[][]{
		{"Student1","Raju"},
		{"Student2","Archana"},
		{"Student3","Laxmiputra"}
	};
	return data;
}
@Test(dataProvider="Students")
void studentDetails(String student,String name) {
	System.out.println("The name of"+ student+ "is"  + name);

}
}
