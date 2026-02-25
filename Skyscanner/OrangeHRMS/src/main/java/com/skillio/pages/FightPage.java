package com.skillio.pages;

import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;
import org.testng.asserts.Assertion;

import com.skillio.base.Keyword;
import com.skillio.base.Locator;
import com.skillio.utils.WaitFor;

/**
 * This class represents the Fight Page of the application.
 */

public class FightPage {
	Logger log = LogManager.getLogger(FightPage.class);

	public FightPage() {
		PageFactory.initElements(Keyword.driver, this);

	}

	@FindBy(css = "h2[class=\"BpkText_bpk-text__ODI4Y BpkText_bpk-text--heading-2__OWExO BpkText_bpk-text--text-primary-inverse__NTgzN Homepage_headerStrapline__YjM1Z\"]")
	public WebElement getTitleOfPage;

	@FindBy(css = "div[class=\"ChipDropdown_PopoverTarget__MWMyN\"]")
	public WebElement selectDropDownOption;

	@FindBy(css = "label#originInput-label")
	public WebElement fromOptionTxtBx;

	@FindBy(css = "input#originInput-input")
	public WebElement fromButtonSearch;

	@FindBy(css = "li span[data-testid=\"ONE_WAY\"]")
	public WebElement oneWayOption;

	@FindBy(css = "input#destinationInput-input")
	public WebElement toOptionTxtBx;

	@FindBy(css = "button[data-testid=\"depart-btn\"]>span:nth-child(1)")
	public WebElement dateSelectTxtBx;

	@FindBy(css = "div[class=\"CustomCalendar_CalendarGroup__ZWNhY\"] h2")
	public WebElement specificDate;

	@FindBy(css = "div[class=\"CustomCalendar_header__NjY0M\"] button:nth-child(2)")
	public WebElement nextMonth;

	@FindBy(css = "div[data-testid=\"dateContainer\"] div button")
	public WebElement specificDateSelect;

	@FindBy(css = "div[class=\"MonthSelector_MonthContent__NmQxN\"] div div button")
	public WebElement flexibleMonthYearBtn;

	@FindBy(css = "button[class=\"BpkButton_bpk-button__NDRjO BpkButton_bpk-button--large__NTAzM BpkButton_bpk-button--featured__ODFhM DatePickerFooter_SearchButton__MWQ2M\"]")
	public WebElement applyBtn;

	@FindBy(css = "button[title=\"More Adults\"]")
	public WebElement adultIncreamentBtn;

	@FindBy(css = "button[data-testid=\"traveller-button\"]")
	public WebElement travelAndcabinBtn;

	@FindBy(css = "button[data-testid=\"desktop-cta\"]")
	public WebElement sarchBtn;

	@FindBy(css = "button[class=\"BpkButton_bpk-button__NDRjO BpkButton_bpk-button--featured__ODFhM CabinClassTravellersSelector_DoneButton__YmRmY\"]")
	public WebElement travellerApplyBtn;

	public boolean isResultDisplayed() {
		try {
			return getTitleOfPage.isDisplayed();
		} catch (Exception e) {

			return false;
		}
	}

	public void selectCheckBox(String name) {
		List<WebElement> checkboxes = Keyword.driver.findElements(By.cssSelector(Locator.labelCheckbox));
		for (WebElement checkbox : checkboxes) {
			if (checkbox.getText().equals(name)) {
				checkbox.click();
				break;
			}
		}

	}

	public void setChildrenSection(String data) throws InterruptedException {
		String[] age = data.split(",");
		int requiredChildren = age.length;
		// int required=Integer.parseInt(data);
		WebElement childcountelement = Keyword.driver.findElement(By.cssSelector(Locator.childoption));
		String text = childcountelement.getText().replaceAll("[^0-9]", "").trim();
		int ccurrentChildren = text.isEmpty() ? 0 : Integer.parseInt(text);

		WebElement plusBtn = Keyword.driver.findElement(By.cssSelector(Locator.childIncrementButton));
		WebElement minusBtn = Keyword.driver.findElement(By.cssSelector(Locator.childDecreaseButton));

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

		List<WebElement> ageDropdowns = Keyword.driver.findElements(By.cssSelector(Locator.childAgeDropdown));
		Assertion asser = new Assertion();
		asser.assertEquals(ageDropdowns.size(), requiredChildren, "child age dropdown count not matched");
		log.info("child age dropdown count matched:" + ageDropdowns.size());
		// selecting age from dropdown
		for (int i = 0; i < ageDropdowns.size() && i < age.length; i++) {
			Select select = new Select(ageDropdowns.get(i));
			select.selectByVisibleText(age[i].trim());
			log.info("child" + (i + 1) + " age selected:" + age[i]);
			Thread.sleep(2000);
			
		//	WaitFor.elementtoClick(By.cssSelector(Locator.childAgeDropdown));

			travellerApplyBtn.click();

		}

	}

	public void travellerSelect(String reqAge) {
		int reqAdult = Integer.parseInt(reqAge);
		for (int i = 1; i < reqAdult; i++) {
			adultIncreamentBtn.click();
			WaitFor.elementtoClick(By.cssSelector(Locator.adultIncrementButton));

		}

	}

	public void flexibleDate(String monthyear) {
		List<WebElement> monthyearlist = Keyword.driver.findElements(By.cssSelector(Locator.monthYearTexts));
		for (WebElement monthyeartext : monthyearlist) {
			if (monthyeartext.getText().equals(monthyear)) {
				monthyeartext.click();
				break;
			}

		}

	}

	public void specificDateSelect(String year, String date) throws InterruptedException {
		while (true) {
			String curentmonthyear = specificDate.getText();
			if (curentmonthyear.equals(year)) {
				break;
			} else {
				nextMonth.click();
			}
		}
		List<WebElement> alldays = Keyword.driver.findElements(By.cssSelector(Locator.specificDateselect));

		for (WebElement day : alldays) {
			if (day.getText().equals(date)) {
				day.click();
				break;
			}

		}

	}

	public void enterDestinationFightOption(String destination) throws InterruptedException {
		Thread.sleep(1000);
		toOptionTxtBx.click();
		toOptionTxtBx.clear();
		toOptionTxtBx.sendKeys(destination);
		WaitFor.elementtoClick(By.cssSelector(Locator.toList));
		toOptionTxtBx.sendKeys(Keys.ENTER);
		log.info("destination entered:" + destination);
	}

	public void enterSourceFightOption(String source) throws InterruptedException {
		WaitFor.presenceOfElement(By.cssSelector(Locator.fromOption));
		fromOptionTxtBx.click();
		fromButtonSearch.sendKeys(source);
		WaitFor.elementtoClick(By.cssSelector(Locator.fromList));
		fromButtonSearch.sendKeys(Keys.ENTER);
		log.info("source entered:" + source);

	}

	public void selectDropDownList(String option) throws InterruptedException {
		Thread.sleep(1000);
	//	waitFor.presenceOfElement(By.cssSelector(Locator.dropDownOption));
		selectDropDownOption.click();
		WaitFor.presenceOfElement(By.cssSelector(Locator.dropDownOption));
		if (option.equalsIgnoreCase("oneway")) {
			oneWayOption.click();
		}

	}

	// broken links
	@FindBy(tagName = "a")
	public List<WebElement> brokenLinks;

	public void brokenLinkTest() throws InterruptedException {

		List<WebElement> links = brokenLinks;
		log.info("Total links found: " + links.size());
		for (WebElement element : links) {
			String url = element.getAttribute("href");

			if (url == null || url.isEmpty()) {

				log.info("URL is either not configured for anchor tag or it is empty");

				continue;
			}

			try {
				HttpURLConnection connection = (HttpURLConnection) (new URL(url).openConnection());
				connection.setRequestMethod("HEAD");
				connection.connect();
				int respCode = connection.getResponseCode();

				if (respCode >= 400) {
					System.out.println(url + " is a broken link. Response code: " + respCode);
				} else {
					System.out.println(url + " is valid. Response code: " + respCode);
				}

			} catch (Exception e) {
				System.out.println("Exception for URL: " + url + " -> " + e.getMessage());
			}
		}

	}

	public String getCurrentUrl() {
		return Keyword.driver.getCurrentUrl();
	}

	@FindBy(css = ".no-results-message") // Update with real selector if available
	WebElement noResultsMessage;

	public boolean isNoResultsDisplayed() {
		return noResultsMessage.isDisplayed();
	}

}
