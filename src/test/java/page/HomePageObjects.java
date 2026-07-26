package page;

import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import uiStore.HomePageLocators;
import utils.ExcelReader;
import utils.LoggerHandler;
import utils.Screenshot;
import utils.WebDriverHelper;




public class HomePageObjects {
	
	WebDriver driver;
	HomePageLocators homePageUi=new HomePageLocators();
	
	
	public void clickOnLaptop(WebDriver driver,ExtentTest test) {
		try {
			WebDriverHelper helper=new WebDriverHelper(driver);
			helper.clickOnElement(homePageUi.laptop);
		    Thread.sleep(3000);
		    test.log(Status.PASS, "Click on Laptop Successfully");
		    Screenshot.takescreenshot(driver, "Santosh");
		    
		}
		catch(Exception e) {
			e.printStackTrace();
		}	
	}
	
	public void clickOnMacBoobPro(WebDriver driver,ExtentTest test) {
		try {
			WebDriverHelper helper=new WebDriverHelper(driver);
			helper.javascriptScroll(homePageUi.macBookPro);
			Thread.sleep(2000);
			helper.clickOnElement(homePageUi.macBookPro);
			Thread.sleep(4000);
			test.log(Status.PASS, "Click on MACBook Pro Successfully");
			LoggerHandler.logInfo("Click on MACBOOK Successfull");
		}
		catch(Exception e) {
			e.printStackTrace();
		}
	}
	
	public void clickOnAddToCart(WebDriver driver) {
		try {
			WebDriverHelper helper=new WebDriverHelper(driver);
			helper.clickOnElement(homePageUi.addToCart);
			Thread.sleep(4000);
			driver.switchTo().alert().accept();
			Thread.sleep(2000);
			
		}
		catch(Exception e) {
			e.printStackTrace();
		}
	}
	
	public void clickOnCart(WebDriver driver) {
		try {
			WebDriverHelper helper=new WebDriverHelper(driver);
			helper.clickOnElement(homePageUi.cart);
			Thread.sleep(2000);
			LoggerHandler.logInfo("Product available on Cart");
		}
		catch(Exception e) {
			e.printStackTrace();
		}
	}
	
	public void clickOnPlaceOrder(WebDriver driver) {
		try {
			WebDriverHelper helper=new WebDriverHelper(driver);
			helper.clickOnElement(homePageUi.placeOrder);
			Thread.sleep(2000);
		}
		catch(Exception e) {
			e.printStackTrace();
		}
	}
	
	public void enterName(WebDriver driver) {
		try {
			WebDriverHelper helper=new WebDriverHelper(driver);
			helper.clickOnElement(homePageUi.name);
			helper.sendKeys(homePageUi.name, "Santosh Kumar Swain");
			//ExcelReader.ReadData("/Demoblaze/Testdata/DemoBlaze.xlsx", "Name", 0, 0);
			Thread.sleep(2000);
			
		}
		catch(Exception e) {
			e.printStackTrace();
		}
	}
	
	public void enterCountry(WebDriver driver) {
		try {
			WebDriverHelper helper=new WebDriverHelper(driver);
			helper.clickOnElement(homePageUi.country);
			helper.sendKeys(homePageUi.country, "India");
			Thread.sleep(2000);
		}
		catch(Exception e) {
			e.printStackTrace();
		}
	}
	
	public void enterCity(WebDriver driver) {
		try {
			WebDriverHelper helper=new WebDriverHelper(driver);
			helper.clickOnElement(homePageUi.city);
			helper.sendKeys(homePageUi.city, "CTC");
			Thread.sleep(2000);
		}
		catch(Exception e) {
			e.printStackTrace();
		}
	}
	
	public void enterCard(WebDriver driver) {
		try {
			WebDriverHelper helper=new WebDriverHelper(driver);
			helper.clickOnElement(homePageUi.card);
			helper.sendKeys(homePageUi.card, "9087676567876");
			Thread.sleep(2000);
		}
		catch(Exception e) {
			e.printStackTrace();
		}
	}
	
	public void enterMonth(WebDriver driver) {
		try {
			WebDriverHelper helper=new WebDriverHelper(driver);
			helper.clickOnElement(homePageUi.month);
			helper.sendKeys(homePageUi.month, "July");
			Thread.sleep(2000);
		}
		catch(Exception e) {
			e.printStackTrace();
		}
	}
	
	public void enterYear(WebDriver driver) {
		try {
			WebDriverHelper helper=new WebDriverHelper(driver);
			helper.clickOnElement(homePageUi.year);
			helper.sendKeys(homePageUi.year, "2024");
			Thread.sleep(2000);
			LoggerHandler.logInfo("Successfully Enter all the details");
		}
		catch(Exception e) {
			e.printStackTrace();
		}
	}
	
	public void clickOnPurchase(WebDriver driver) {
		try {
			WebDriverHelper helper=new WebDriverHelper(driver);
			helper.clickOnElement(homePageUi.purchase);
			Thread.sleep(4000);
			Screenshot.takescreenshot(driver, "Raj");
			LoggerHandler.logInfo("Purchase Successfully");
		}
		catch(Exception e) {
			e.printStackTrace();
		}
	}
	
	public void clickOnOK(WebDriver driver) {
		try {
			WebDriverHelper helper=new WebDriverHelper(driver);
			helper.clickOnElement(homePageUi.ok);
			Thread.sleep(2000);
			LoggerHandler.logInfo("Suceefully Landed on HomePage");
		}
		catch(Exception e) {
			e.printStackTrace();
		}
	}
	

}
