package com.flightautomation.base;
 
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
 
public class DriverSetup
{
	private static WebDriver driver = null;
 
     public static WebDriver getDriver(String browser)
     {
        if(driver==null)
        {
        	if(browser.equalsIgnoreCase("Chrome"))
            {
            	driver=new ChromeDriver();
            }
            else
            {
            	driver=new EdgeDriver();
            }
        }
        return driver;
    }
 
}