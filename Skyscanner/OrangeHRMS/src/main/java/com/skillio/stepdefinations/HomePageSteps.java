package com.skillio.stepdefinations;

import com.skillio.base.Keyword;
import com.skillio.pages.FightPage;

import io.cucumber.java.en.And;
import io.cucumber.java.en.But;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class HomePageSteps {
	@Given("Browser is Open and Skyscanner Is Launched")
	public void launchBrowserAndUrl() {
		Keyword.openBrowser("firefox");
		Keyword.launchAppUrl("https://www.skyscanner.co.in");

	}
	@When("यूजर क्लिक ऑन ड्राप डाउन ऑप्शन फॉर सेलेक्टिंग वन वे ऑप्शन")
	public  void selectDropDownOption() throws InterruptedException {
		FightPage fightPage=new FightPage();
		Thread.sleep(2000);
		fightPage.selectDropDownList("oneway");
		
}
	@And("user enter source and Destination Option")
	public  void sendSourceOption() throws InterruptedException {
		FightPage fightPage = new FightPage();
		Thread.sleep(2000);
		fightPage.enterSourceFightOption("pune");
		fightPage.enterDestinationFightOption("goa");
		
	}
	
	@Then("user select date and click on search button")
	public void selectDate() throws InterruptedException {
		FightPage fightPage = new FightPage();
		Thread.sleep(2000);
		fightPage.dateSelectTxtBx.click();
		fightPage.specificDateSelect("March", "12");
	

	}
	
	
}
