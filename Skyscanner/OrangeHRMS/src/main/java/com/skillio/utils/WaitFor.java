package com.skillio.utils;

import java.time.Duration;
import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.skillio.base.Keyword;

public class WaitFor {
	
	static WebDriverWait wait;
	
	static{
		wait = new WebDriverWait(Keyword.driver, Duration.ofSeconds(30));
		wait.pollingEvery(Duration.ofMillis(500));
		wait.ignoring(NoSuchElementException.class);
		wait.withMessage("Element is not found within the time specified");
		
	}
	public static void presenceOfElement(By element) {
    wait.until(ExpectedConditions.presenceOfElementLocated(element));
	}

	public static void elementtoClick(By element) {
        wait.until(ExpectedConditions.elementToBeClickable(element));
    }

}
