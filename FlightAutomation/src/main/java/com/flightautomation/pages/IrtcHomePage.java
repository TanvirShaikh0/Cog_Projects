package com.flightautomation.pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;

public class IrtcHomePage 
{
	WebDriver driver;
	WebDriverWait wait;

	public IrtcHomePage(WebDriver driver) 
	{
		this.driver = driver;
		PageFactory.initElements(driver, this);
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}

	@FindBy(id = "stationFrom")
	WebElement fromInput;

	@FindBy(id = "stationTo")
	WebElement toInput;

	@FindBy(id = "originDate")
	WebElement datePicker;

	@FindBy(xpath = "//span[@class='act active-red']")
	WebElement todayDate;

	@FindBy(id = "noOfpaxEtc")
	WebElement paxDropdown;

	@FindBy(id = "travelClass")
	WebElement travelClass;

	@FindBy(xpath = "//button[@type='submit']")
	WebElement searchButton;



	public String urlCheck()
	{
		String urlCheck = driver.getCurrentUrl();
		return urlCheck;
	}



	public String enterFrom(String from) 
	{

		fromInput.click();
		fromInput.sendKeys(from);


		try {
			new WebDriverWait(driver, Duration.ofSeconds(2))
			.until(driver1 -> false); // This will wait until timeout
		} 
		catch (TimeoutException e) 
		{

		}

		fromInput.sendKeys(Keys.ARROW_DOWN);
		fromInput.sendKeys(Keys.ENTER);
		String fromValue = fromInput.getAttribute("value");
		return fromValue;

	}
	public String enterTo(String to) 
	{
		toInput.click();
		toInput.sendKeys(to);
		try {
			new WebDriverWait(driver, Duration.ofSeconds(2))
			.until(driver1 -> false); // This will wait until timeout
		} 
		catch (TimeoutException e) 
		{

		}
		toInput.sendKeys(Keys.ARROW_DOWN);
		toInput.sendKeys(Keys.ENTER);
		String toValue = toInput.getAttribute("value");
		return toValue;

	}

	public String selectTodayDate() {

		datePicker.click();
		String date01 = todayDate.getText();
		String date02 = date01.substring(0,2);
		todayDate.click();
		return date02;

	}

	public void selectBusinessClass() {
		wait.until(ExpectedConditions.elementToBeClickable(paxDropdown)).click();
		new Select(travelClass).selectByVisibleText("Business");
	}

	public void clickSearch() {
		wait.until(ExpectedConditions.elementToBeClickable(searchButton)).click();
	}

}
