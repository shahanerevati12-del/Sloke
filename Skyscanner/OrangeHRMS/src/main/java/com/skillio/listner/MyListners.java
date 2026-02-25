package com.skillio.listner;

import org.apache.logging.log4j.core.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.skillio.base.Keyword;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.apache.logging.log4j.LogManager;
public class MyListners implements ITestListener {
		Logger LOG =  (Logger) LogManager.getLogger(MyListners.class);

		// when test case starts
		@Override
		public void onTestStart(ITestResult result) {
			LOG.info("Test Case Started");
		}

		// this method will execute after every test pass
		@Override
		public void onTestSuccess(ITestResult result) {
			LOG.info("Run on every success");
		}

		// this method will execute after every test fails
		@Override
		public void onTestFailure(ITestResult result) {
			LOG.info("Screenshot capture on every failure");

			// take screenshot with timestamp and test case name
			String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());

			File file = ((TakesScreenshot) Keyword.driver).getScreenshotAs(OutputType.FILE);
			try {
				FileUtils.copyFile(file, new File(
						System.getProperty("user.dir") + "/Screenshots/" + result.getName() + "_" + timestamp + ".png"));

			} catch (IOException e) {
				e.printStackTrace();
			}
		}
	}


