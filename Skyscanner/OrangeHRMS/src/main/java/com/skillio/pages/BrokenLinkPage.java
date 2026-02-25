package com.skillio.pages;

import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.skillio.base.Keyword;

public class BrokenLinkPage {
	

	// constructor
	public BrokenLinkPage() {
		PageFactory.initElements(Keyword.driver, this);
	}

	// brokenLinkTest
	@FindBy(tagName = "a")
	public List<WebElement> brokenLinks;

	public void brokenLinkTest() throws InterruptedException {
		
		    List<WebElement> links = brokenLinks;
		    System.out.println("Total links found: " + links.size());

		    for (WebElement element : links) {
		        String url = element.getAttribute("href");

		        if (url == null || url.isEmpty()) {
		            System.out.println("URL is empty or null");
		            continue;
		        }

		        try {
		            HttpURLConnection connection = (HttpURLConnection)(new URL(url).openConnection());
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
}
