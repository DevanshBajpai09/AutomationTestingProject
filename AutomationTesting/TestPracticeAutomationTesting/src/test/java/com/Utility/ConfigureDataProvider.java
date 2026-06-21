package com.Utility;

import java.io.FileInputStream;
import java.util.Properties;

public class ConfigureDataProvider {
	Properties pro;
	String ConfirgureFilePath = "C:\\AutomationTesting\\TestPracticeAutomationTesting\\configuration\\configure.properties";
	
	public ConfigureDataProvider(){
		try {
			
			FileInputStream file = new FileInputStream(ConfirgureFilePath);
			pro = new Properties();
			pro.load(file);
		}catch(Exception e) {
			System.out.println("Some error occured in ConfigureDataProvider" +e.getMessage());
			
		}
		
	}
	
	public String getBrowser() {
		return pro.getProperty("Browser");
	}
	
	public String getAppUrl() {
		return pro.getProperty("Url");
	}
	
	public String getDataSource() {
	    return pro.getProperty("DataSource");
	}
	public String getDBUrl() {
	    return pro.getProperty("DB_URL");
	}

	public String getDBUser() {
	    return pro.getProperty("DB_USER");
	}

	public String getDBPassword() {
	    return pro.getProperty("DB_PASSWORD");
	}

}
