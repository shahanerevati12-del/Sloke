package com.skillio.base;



import org.apache.logging.log4j.LogManager;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import com.skillio.utils.Environment;

public class SetUP {
	
String baseDir=System.getProperty("user.dir");
	
    @Parameters("browser-name")
	@BeforeMethod
	public void setUp(@Optional String browseName) throws InterruptedException
	{
    	String baseDir=System.getProperty("user.dir");
    	
    	if(browseName==null) {
    		browseName=Environment.getbrowserName();
    	}
        
		Keyword.openBrowser(browseName);
		String env=System.getProperty("env");
	  String url=Environment.getAppURL(env);
		Thread.sleep(1000);
		//WebDriverWait.wait=new WebDriverWait(keyword.driver,Duration.ofSeconds(60));
		Keyword.launchAppUrl(url);
		
	
	}
	@AfterMethod
	public void tearDown() throws Exception {
		Keyword.quiteBrowser();
	}

}

