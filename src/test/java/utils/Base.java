package utils;

import java.io.FileInputStream;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Base {
	
	WebDriver driver;
	public WebDriver openBrowser() {
		try {
			
			Properties ps=new Properties();
			FileInputStream fs=new FileInputStream("./config/browser.properties");
			ps.load(fs);
			driver=new ChromeDriver();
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
