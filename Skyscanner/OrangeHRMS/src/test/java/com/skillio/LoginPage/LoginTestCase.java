package com.skillio.LoginPage;



import static org.testng.Assert.assertEquals;

import java.sql.Driver;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.core.Logger;
import org.apache.logging.log4j.core.util.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.support.ui.Wait;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.skillio.base.Keyword;
import com.skillio.base.Locator;
import com.skillio.base.SetUP;
import com.skillio.pages.BrokenLinkPage;
import com.skillio.pages.FightPage;
import com.skillio.utils.WaitFor;


@Listeners(com.skillio.listner.MyListners.class)
public class LoginTestCase extends SetUP {

	 Logger log = (Logger) LogManager.getLogger(LoginTestCase.class);
	@Test(description = "tc001-verified fight button")
	public static void verifyFightButtonTest() throws InterruptedException {

		Thread.sleep(2000);
		Keyword.getTitle("css", Locator.titleOfPage);
		Keyword.clickElement("css", Locator.dropDownOption);
		WaitFor.presenceOfElement(By.cssSelector(Locator.dropDownOption));
		Keyword.selectDropDowmList("oneway");
		Keyword.clickElement("css", Locator.fromOption);
		Keyword.enterText("css", Locator.fromButtonsearch, "pune");
		WaitFor.elementtoClick(By.cssSelector(Locator.fromList));
		// Keyword.clickElement("css", Locator.fromButtonSelect);
		Keyword.hitEnter("css", Locator.fromButtonsearch);

		Keyword.enterText("css", Locator.toButtonSearch, "goa");
		WaitFor.elementtoClick(By.cssSelector(Locator.toList));
		Keyword.hitEnter("css", Locator.toButtonSearch);
		Keyword.clickElement("css", Locator.dateSelect);
		WaitFor.presenceOfElement(By.cssSelector(Locator.dateSelect));
		Keyword.specificDate("March", "12");

		// Keyword.flexibleDate("March 2026");
		Keyword.clickElement("css", Locator.applyButton);
		WaitFor.elementtoClick(By.cssSelector(Locator.travellerAndcabinButton));
		Keyword.clickElement("css", Locator.travellerAndcabinButton);
		Keyword.travellerAndChildClass(4);
		Keyword.setChildCount("2,6");
		WaitFor.elementtoClick(By.cssSelector(Locator.childAgeDropdown));
		Keyword.selectCheckBox("Direct flights");
		WaitFor.presenceOfElement(By.cssSelector(Locator.searchButton));
		Keyword.clickElement("css", Locator.searchButton);
	}
	
	@Test(description ="Valid Source and Destination" )
	public void verifyFightOptionUsingPOM() throws InterruptedException {
	
		FightPage fightPage=new FightPage();
		//BrokenLinkPage linkPage=new BrokenLinkPage();
		
		//fightPage.getTitleOfPage.getText();
		Thread.sleep(2000);
		fightPage.selectDropDownList("oneway");
		fightPage.enterSourceFightOption("pune");
		fightPage.enterDestinationFightOption("goa");
		fightPage.dateSelectTxtBx.click();
		fightPage.specificDateSelect("March","12");
		fightPage.applyBtn.click();
		fightPage.travelAndcabinBtn.click();
		fightPage.travellerSelect("5");
		fightPage.setChildrenSection("3,7,6");
		fightPage.selectCheckBox("Direct flights");
		fightPage.sarchBtn.click();
		//fightPage.brokenLinkTest();
	


	}

	@Test(description ="InValid Source and Destination with Same Source And Destination" )
	public void verifyFightOptionUsingNegativePOM() throws InterruptedException {
		FightPage fightPage=new FightPage();
		//BrokenLinkPage linkPage=new BrokenLinkPage();
		
		//fightPage.getTitleOfPage.getText();
		fightPage.selectDropDownList("oneway");
		fightPage.enterSourceFightOption("pune");
		fightPage.enterDestinationFightOption("pune");
		fightPage.dateSelectTxtBx.click();
		fightPage.specificDateSelect("March","12");
		fightPage.applyBtn.click();
		fightPage.travelAndcabinBtn.click();
		fightPage.travellerSelect("4");
		fightPage.setChildrenSection("3,7");
		fightPage.selectCheckBox("Direct flights");
		fightPage.brokenLinkTest();
		
		String currentUrl = fightPage.getCurrentUrl();
	    org.testng.Assert.assertTrue(currentUrl.contains("search"), "Should navigate to search results page");

	    // Check for no results or invalid response
	    boolean noResults = fightPage.isNoResultsDisplayed(); // handle with try/catch if element may not exist
	    org.testng.Assert.assertTrue(noResults, "No results should be displayed for same source and destination");
		fightPage.sarchBtn.click();

	}
	
	
	
	
}
