package runner;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import page.HomePageObjects;
import utils.Base;
import utils.Reporter;



public class Test_Run {
	
	public WebDriver driver;
	Base baseObj=new Base();
	HomePageObjects homePageObj=new HomePageObjects();
	ExtentReports extentReportsObj;
	ExtentTest extentTestObj;
	
	@BeforeTest
    public void beforeStartingTestCases() {
		extentReportsObj = Reporter.generateExtentReport("DemoBlaze");
    }
	
	@BeforeMethod
	public void startTest() {
		driver=baseObj.openBrowser();
	}
	
	@Test
	public void test() {
		
		extentTestObj = extentReportsObj.createTest("DEMO");
		homePageObj.clickOnLaptop(driver,extentTestObj);
		homePageObj.clickOnMacBoobPro(driver,extentTestObj);
		homePageObj.clickOnAddToCart(driver);
		homePageObj.clickOnCart(driver);
		homePageObj.clickOnPlaceOrder(driver);	
		homePageObj.enterName(driver);
		homePageObj.enterCountry(driver);
		homePageObj.enterCity(driver);
		homePageObj.enterCard(driver);
		homePageObj.enterMonth(driver);
		homePageObj.enterYear(driver);
		homePageObj.clickOnPurchase(driver);
		homePageObj.clickOnOK(driver);
	}
	
	
	@AfterMethod
	public void endTest() {
		driver.quit();
	}
	
	@AfterTest
    public void AfterCompletingAllTestCases() {
        extentReportsObj.flush();
    }
	
}
