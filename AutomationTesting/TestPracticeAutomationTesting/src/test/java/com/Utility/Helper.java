package com.Utility;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.maven.shared.utils.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class Helper {
	WebDriver driver;
	
	@SuppressWarnings("deprecation")
	public static void capturedScreenShot(WebDriver driver) {
		try {
			TakesScreenshot ts = (TakesScreenshot) driver;
			File source = ts.getScreenshotAs(OutputType.FILE);
			FileUtils.copyFile(source , new File("./ScreenShot/TestPracticeAutomation" + getCurrentDate() + ".png"));
			System.out.println("Captured Screen Shot on Failure");
			
		}catch(Exception e) {
			System.out.println("The error occured at Helper Class" +e.getMessage());
			
		}
		
		
		
		
	}
	
	public static String getCurrentDate() {
		SimpleDateFormat customFormat = new SimpleDateFormat("MM_dd_yyyy_HH_mm_ss");
		Date currentDate = new Date();
		return customFormat.format(currentDate);
		
	}

}
