package com.demowebshop.generic_utility;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class FileUtility {
	
	public final String filePath= "./src/test/resources/Dws_TestData/CommonDataLogin.properties";
	
	public String  fetchDataFromPropertyFile(String keyName) throws IOException {
		
		FileInputStream fis = new FileInputStream(filePath);
		Properties prop = new Properties();
		prop.load(fis);
		fis.close();
		return prop.getProperty(keyName);
	
		
	}

}
