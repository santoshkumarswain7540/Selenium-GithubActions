package utils;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

import org.apache.log4j.Logger;
import org.apache.log4j.PropertyConfigurator;

public class LoggerHandler {
	 public static Logger logger = Logger.getLogger(LoggerHandler.class);
	 
	 static{
		    LocalDateTime c = LocalDateTime.now(ZoneId.of("Asia/Kolkata"));
		    DateTimeFormatter f = DateTimeFormatter.ofPattern("yyyy-MM-dd_hh-mm-ss");
		    String formattedDt = c.format(f);
	        System.setProperty("logfilename", "./logs/logfile"+formattedDt+".log");
	        PropertyConfigurator.configure("./logfile/log.properties");
	 }
	 public static void logInfo(String message) {
		 	LoggerHandler.logger.info(message);
	    }

	public static void logDebug(String message) {
			LoggerHandler.logger.debug(message);
	    }

	    public static void logWarn(String message) {
	    	LoggerHandler.logger.warn(message);
	    }

	    public static void logError(String message) {
	        LoggerHandler.logger.error(message);
	    }

	    public static void logFatal(String message) {
	    	LoggerHandler.logger.fatal(message);
	    }

	    public static void logTrace(String message) {
	    	LoggerHandler.logger.trace(message);
	    }
}
