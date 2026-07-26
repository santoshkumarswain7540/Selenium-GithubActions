package utils;
 
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
 
public class Reporter {
	private static ExtentReports reports;
	private static ExtentSparkReporter extentSparkReporter;
	public static String path;
	public static ExtentReports generateExtentReport(String reportName) {
		path = "./reports/"+reportName+"_";
        LocalDateTime c = LocalDateTime.now(ZoneId.of("Asia/Kolkata"));
        DateTimeFormatter f = DateTimeFormatter.ofPattern("yyyy-MM-dd_hh-mm-ss");
        String formattedDt = c.format(f);
        path+=formattedDt+".html";
		try {
	        if(reports == null) {
	        	reports = new ExtentReports();
	        	extentSparkReporter = new ExtentSparkReporter(path);
	        	reports.attachReporter(extentSparkReporter);
	        	return reports;
	        }
	        else {
	        	return reports;
	        }
		}
		catch(Exception e) {
			e.printStackTrace();
			return null;
		}
	}
}