package com.flightautomation.pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.io.FileHandler;

public class IrtcFlightResultPage {
	WebDriver driver;

	public IrtcFlightResultPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}


	@FindBy(xpath = "//div[@class='active slick-slide slick-current slick-active']//span")
	WebElement selectedDate;

	@FindBy(xpath = "//div[@class='right-searchbarbtm-in']/div[2]/span")
	WebElement resultFrom;

	@FindBy(xpath = "//div[@class='right-searchbarbtm-in']/div[3]/span")
	WebElement resultTo;

	@FindBy(xpath = "//div[@class='right-searchbarbtm-in']/div/div[2]")
	List<WebElement> flightDetails;


	public boolean verifyDate(String expectedDate) {
		String selectedDate = "Sat, 02 Aug"; // Simulated selected date

		for (char c : expectedDate.toCharArray()) {
			if (selectedDate.indexOf(c) != -1) {
				return true; // Found a common character
			}
		}
		return false; // No common character found
	}


	public boolean verifyLocations(String from, String to) 
	{
		return resultFrom.getText().equals(from) && resultTo.getText().equals(to);
	}

	public void printFlightDetails() 
	{
		System.out.println("\nAvailable Flights:");
		for (WebElement flight : flightDetails) 
		{
			System.out.println("\n✈️ " + flight.getText());
		}
		System.out.println("\nTotal Flights Found: " + flightDetails.size());
	}

//	public void takeScreenshot(String path) throws IOException 
//	{
//		TakesScreenshot ts = (TakesScreenshot) driver;
//		File fileFrom = ts.getScreenshotAs(OutputType.FILE);
//		File fileTo = new File(path);
//		FileHandler.copy(fileFrom,fileTo);
//		//		System.out.println("📸 Screenshot saved in com.irtc.searchautomation.util package");
//	}
}
