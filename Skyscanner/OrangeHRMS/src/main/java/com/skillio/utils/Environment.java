package com.skillio.utils;

public class Environment {
	
private static	String baseDir=System.getProperty("user.dir");
private static	String filePath="/src/main/resources/environment.properties";
	
public static String  getbrowserName(){
	return PropertiesUtils.readProperty(baseDir+filePath, "browser_name");
		
	}

public static String getAppURL(String env) {
	System.out.println("lauching test on "+env+" environment");
			
	return PropertiesUtils.readProperty(baseDir+filePath,env+ "_app_url");
	
}
	

}
