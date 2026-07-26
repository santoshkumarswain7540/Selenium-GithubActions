package utils;
 
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.format.DateTimeFormatter;
import java.util.Base64;
import org.apache.commons.io.FileUtils;
//import org.apache.poi.util.IOUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
//import com.aventstack.extentreports.ExtentTest;

 
public class Screenshot {
	public static String takescreenshot(WebDriver driver,String filename) 
	{
		DateTimeFormatter timeformat = DateTimeFormatter.ofPattern("HH-mm-ss");
		String dat=java.time.LocalDate.now().toString();
		String tim=timeformat.format(java.time.LocalTime.now()).toString();
		String screenshotname=filename+"_"+dat+"_"+tim+".png";
	    try {
	    	TakesScreenshot t=(TakesScreenshot)driver;
	    	File source=t.getScreenshotAs(OutputType.FILE);
			FileUtils.copyFile(source, new File("./screenshot/"+screenshotname));
		} catch (IOException e) {
			e.printStackTrace();
		}
	    return "./screenshot/"+screenshotname;
	}
//	public static String addScreenshotToReport(ExtentTest logger,WebDriver driver,String filename)
//	{
//		String encodedString=null;
//		try {
//			String screenshotPath=takescreenshot(driver,filename);
//			byte[] imagebytes=IOUtils.toByteArray(new FileInputStream(screenshotPath));
//			encodedString=Base64.getEncoder().encodeToString(imagebytes);
//		} catch (IOException e) {
//			e.printStackTrace();
//		}
//		return encodedString;
//	}
}