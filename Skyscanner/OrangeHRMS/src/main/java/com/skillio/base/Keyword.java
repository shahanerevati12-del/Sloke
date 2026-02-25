package com.skillio.base;

import java.time.Duration;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import com.skillio.errors.InvalidBrowserNameError;
import com.skillio.exception.InvalidLocatorException;

public class Keyword {
	public static RemoteWebDriver driver;

//	public static Actions action;
	public static void openBrowser(String browserName) {
		FirefoxOptions option = new FirefoxOptions();
		option.addArguments("--incognito");
		option.addPreference("dom.webnotifications.enabled", false);
		// Actions action=new Actions(driver);

		if (browserName == null) {
			System.out.println("invalid Browser name: chrome");
			browserName = "firefox";
		}
		if (browserName.equalsIgnoreCase("chrome")) {
			driver = new ChromeDriver();

		} else if (browserName.equalsIgnoreCase("firefox")) {
			driver = new FirefoxDriver(option);
		} else {
			throw new InvalidBrowserNameError(browserName);
		}

	}

	public static void launchAppUrl(String url) {
		driver.get(url);

	}

	public static void enterText(String locatorType, String locator, String text) {
		getWebElement(locatorType, locator).sendKeys(text);
	}

	public static void clickElement(String locatorType, String locator) {
		getWebElement(locatorType, locator).click();
		// getWebElement(locatorType, locator).sendKeys(Keys.ENTER);
	}

	public static void hitEnter(String locatorType, String locator) {
		getWebElement(locatorType, locator).sendKeys(Keys.ENTER);
	}

	public static WebElement getWebElement(String locatorType, String locator) {
		WebElement element;
		if (locatorType.equalsIgnoreCase("xpath")) {
			element = driver.findElement(By.xpath(locator));
		} else if (locatorType.equalsIgnoreCase("css")) {
			element = driver.findElement(By.cssSelector(locator));

		} else if (locatorType.equalsIgnoreCase("id")) {
			element = driver.findElement(By.id(locator));
		} else {
			throw new InvalidLocatorException(locatorType);
		}
		return element;

	}

	public String getText(String locatorType, String locator) {
		return getWebElement(locatorType, locator).getText();
	}

	public static List<String> getTexts(String locatorType, String locator) {
		List<WebElement> elements = getWebElements(locatorType, locator);
		List<String> elementTexts = new ArrayList<String>();

		for (WebElement element : elements) {
			elementTexts.add(element.getText());
		}
		return elementTexts;

	}

	public static List<WebElement> getWebElements(String locatorType, String locator) {
		List<WebElement> elements;
		if (locatorType.equalsIgnoreCase("xpath")) {
			elements = driver.findElements(By.xpath(locator));
		} else if (locatorType.equalsIgnoreCase("css")) {
			elements = driver.findElements(By.cssSelector(locator));

		} else if (locatorType.equalsIgnoreCase("id")) {
			elements = driver.findElements(By.id(locator));
		} else {
			throw new InvalidLocatorException(locatorType);

		}
		return elements;

	}

	public static void browserNotificationHandle(String BrowserName, String NotificationOption) {
		if (BrowserName.equalsIgnoreCase("chrome")) {
			ChromeOptions options = new ChromeOptions();
			Map<String, Object> prefs = new HashMap<String, Object>();
			if (NotificationOption.equalsIgnoreCase("block")) {
				prefs.put("profile.default notifications", 2);
			} else if (NotificationOption.equalsIgnoreCase("allow")) {
				prefs.put("profile.default notifications", 1);
			}
			options.setExperimentalOption("prefs", prefs);

			driver = new ChromeDriver(options);
		} else if (BrowserName.equalsIgnoreCase("firefox")) {
			FirefoxOptions options = new FirefoxOptions();
			if (NotificationOption.equalsIgnoreCase("block")) {
				options.addPreference("dom.webnotiication.enable", false);
				options.addPreference("dom.push.enable", false);
			} else if (NotificationOption.equalsIgnoreCase("allow")) {
				options.addPreference("dom.webnotiication.enable", true);
				options.addPreference("dom.push.enable", true);
			}
			driver = new FirefoxDriver(options);
		} else {
			System.out.println("invalid browser name");
		}
		// return driver;
	}

	public static void getTitle(String locatorType, String locator) {
		getWebElement(locatorType, locator).getText();
		System.out.println("Title of the page:" + getWebElement(locatorType, locator).getText());
	}

	public static void selectDropDowmList(String option) {
		if (option.equalsIgnoreCase("oneway")) {
			driver.findElement(By.cssSelector(Locator.oneWayOption)).click();
		} else if (option.equalsIgnoreCase("return")) {
			driver.findElement(By.cssSelector(Locator.returnOption)).click();
		} else if (option.equalsIgnoreCase("multicity")) {
			driver.findElement(By.cssSelector(Locator.multiCityOption)).click();
		}

	}
  
	    // select flexible date
	public static void flexibleDate(String monthYear) {
			//WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
			//wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(Locator.monthYearTexts)));
			//while (true) {
              List<WebElement>monthTexts = driver.findElements(By.cssSelector(Locator.monthYearTexts));
              for (WebElement year : monthTexts) {
            	  String yr=year.getText();
            	  if(yr.equalsIgnoreCase(monthYear)) {
            		  year.click();
            		  break;
            	  }
              }
			}
			
			
    // select specific date
	public static void specificDate(String year,String date) {

		while (true) {
			String curentmonthyear = driver.findElement(By.cssSelector(Locator.specificDate)).getText();
			if (curentmonthyear.equals( year)) {
				break;

			} else {
				driver.findElement(By.cssSelector(Locator.nextMonth)).click();
			}
		}
		List<WebElement> alldays = driver.findElements(By.cssSelector(Locator.specificDateselect));

		for (WebElement day : alldays) {
			if (day.getText().equals(date)) {
				day.click();
				break;
			}

		}
	}
	
	public static void travellerAndChildClass(int requiredAge){
		// to child option
	/*	//int requirechild = 8;
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		WebElement childclickelement = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(Locator.adultOption)));
		int currentchilds = Integer.parseInt(childclickelement.getText());
		while (currentchilds < requiredAge) {
			WebElement addchild = driver.findElement(By.cssSelector(Locator.adultIncrementButton));
			addchild.click();
			currentchilds++;
		}
		while (currentchilds > requiredAge) {
			WebElement addchild = driver.findElement(By.cssSelector(Locator.adultIncrementButton));
			addchild.click();
			currentchilds--;

		}*/
		WebElement addAdultBtn=driver.findElement(By.cssSelector(Locator.adultIncrementButton));
		for (int i = 1; i < requiredAge; i++) {
			addAdultBtn.click();
		}
		
		
	}

	
	public static void setChildCount( String data) throws InterruptedException {
		String[]  age=data.split(",");
		int requiredChildren=age.length;
	//	int required=Integer.parseInt(data);
		WebElement childcountelement = driver.findElement(By.cssSelector(Locator.childoption));
		String text=childcountelement.getText().replaceAll("[^0-9]", "").trim();
		int ccurrentChildren=text.isEmpty()?0:Integer.parseInt(text);
		
		WebElement plusBtn=driver.findElement(By.cssSelector(Locator.childIncrementButton));
		WebElement minusBtn=driver.findElement(By.cssSelector(Locator.childDecreaseButton));
		
		while (ccurrentChildren < requiredChildren) {
			plusBtn.click();
			ccurrentChildren++;
			Thread.sleep(2000);
		}
		while (ccurrentChildren > requiredChildren) {
			minusBtn.click();
			ccurrentChildren--;
			Thread.sleep(2000);
		}
		
		List<WebElement> ageDropdowns=driver.findElements(By.cssSelector(Locator.childAgeDropdown));
		for(int i=0;i<ageDropdowns.size() && i<age.length;i++) {
            Select select=new Select(ageDropdowns.get(i));
            select.selectByVisibleText(age[i].trim());
            System.out.println("child"+(i+1)+" age selected:"+age[i]);
            Thread.sleep(2000);
		}
		}
	
	public static void selectCheckBox(String name) {
		List<WebElement>boxes=driver.findElements(By.cssSelector(Locator.labelCheckbox));
		for (WebElement box : boxes) {
			if (box.getText().equalsIgnoreCase(name)) {
				box.click();
				System.out.println(name + " check box selected");
				break;
			}
		}
		

	}

	
	


	public static void quiteBrowser() {
		driver.quit();

	}

}
