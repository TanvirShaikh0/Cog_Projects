package com.flightautomation.util;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ReadFromProperties {
	
	public static String getdata(String key) throws IOException
	{
		Properties prop = new Properties();
		
		FileInputStream fis = new FileInputStream(".\\src\\test\\resources\\config.properties");
		
		prop.load(fis);
		
		String data = prop.getProperty(key);
		
		return data;
		
	}

}
