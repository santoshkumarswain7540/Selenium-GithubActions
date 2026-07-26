package utils;

import java.io.FileInputStream;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class Base {
	
	WebDriver driver;
	public WebDriver openBrowser() {
		try {
			
			Properties ps=new Properties();
			FileInputStream fs=new FileInputStream("./config/browser.properties");
			ps.load(fs);
			ChromeOptions options = new ChromeOptions();

			boolean headless = Boolean.parseBoolean(ps.getProperty("headless"));

			if (headless) {
			    options.addArguments("--headless=new");
			    options.addArguments("--no-sandbox");
			    options.addArguments("--disable-dev-shm-usage");
			    options.addArguments("--window-size=1920,1080");
			}

			driver = new ChromeDriver(options);
		    driver = new ChromeDriver(options);
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
			driver.get(ps.getProperty("url"));	
			
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		return driver;
	}
	

}
