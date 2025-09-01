package com.flightautomation.test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.*;

import com.flightautomation.base.DriverSetup;
import com.flightautomation.pages.IrtcFlightResultPage;
import com.flightautomation.pages.IrtcHomePage;
import com.flightautomation.util.ReadFromExcel;
import com.flightautomation.util.ReadFromProperties;
import com.flightautomation.util.ScreenshotUtil;
import com.flightautomation.listeners.*;


import java.io.IOException;
import java.time.Duration;

public class IrtcAutomationTest extends BaseTest  {

//    WebDriver driver;
    IrtcHomePage homePage;
    IrtcFlightResultPage resultPage;
    String baseUrl;
    String browser;
    String selectedDate;
    String from;
    String to;


@BeforeClass
    public void setUp() throws IOException {
        browser = ReadFromProperties.getdata("browser");
        baseUrl = ReadFromProperties.getdata("url");

        System.out.println("🔧 [Setup] Launching browser: " + browser);
        driver = DriverSetup.getDriver(browser); // This sets BaseTest.driver
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get(baseUrl);
        homePage = new IrtcHomePage(driver);
        System.out.println("✅ [Setup] Navigated to: " + baseUrl);
    }

    @Test(priority = 1)
    public void verifyUrl() {
        System.out.println("🔍 [Step 1] Verifying current URL...");
        String url = homePage.urlCheck();
        System.out.println("🌐 [Step 1] Current URL: " + url);
        Assert.assertEquals(url, baseUrl, "❌ URL mismatch.");
        System.out.println("✅ [Step 1] URL verification passed.");
    }

    @Test(priority = 2, dataProvider = "fromToData", dataProviderClass = ReadFromExcel.class)
    public void enterLocations(String fromCity, String toCity) {
        System.out.println("🛫 [Step 2] Entering flight search locations...");
        this.from = homePage.enterFrom(fromCity);
        this.to = homePage.enterTo(toCity);
        System.out.println("📍 [Step 2] Entered From: " + from + ", To: " + to);
    }

    @Test(priority = 3, dependsOnMethods = "enterLocations")
    public void selectDateAndClass() {
        System.out.println("📅 [Step 3] Selecting today's date and business class...");
        selectedDate = homePage.selectTodayDate();
        System.out.println("📅 [Step 3] Selected Date: " + selectedDate);
        homePage.selectBusinessClass();
        System.out.println("💺 [Step 3] Selected Business Class");
    }

    @Test(priority = 4, dependsOnMethods = "selectDateAndClass")
    public void clickSearchAndWaitForResults() {
        System.out.println("🔍 [Step 4] Clicking search and waiting for results...");
        homePage.clickSearch();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//div[@class='active slick-slide slick-current slick-active']//span")));
        System.out.println("✅ [Step 4] Flight results loaded successfully.");
    }

    @Test(priority = 5, dependsOnMethods = "clickSearchAndWaitForResults")
    public void verifyResultsAndCaptureScreenshot() throws IOException {
        System.out.println("📋 [Step 5] Verifying search results and capturing screenshot...");
        resultPage = new IrtcFlightResultPage(driver);

        boolean dateMatch = resultPage.verifyDate(selectedDate);
        boolean locationMatch = resultPage.verifyLocations(from, to);

        System.out.println("📅 [Step 5] Date Match: " + dateMatch);
        System.out.println("📍 [Step 5] Location Match: " + locationMatch);

        Assert.assertTrue(dateMatch, "❌ Date mismatch.");
        Assert.assertTrue(locationMatch, "❌ Location mismatch.");

        System.out.println("📝 [Step 5] Printing flight details...");
        resultPage.printFlightDetails();

        System.out.println("📸 [Step 5] Capturing screenshot...");
        ScreenshotUtil.captureScreenshot(driver, "flight_result_" + from + "_to_" + to);
        System.out.println("✅ [Step 5] Screenshot saved.");
    }


    @AfterClass
    public void tearDown() {
        System.out.println("🧹 [Teardown] Closing browser...");
        if (driver != null) {
            driver.quit();
        }
        System.out.println("✅ [Teardown] Browser closed.");
    }
}
