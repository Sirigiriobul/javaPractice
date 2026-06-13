package com.BlogSpot.PageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.BlogSpot.Utilities.ElementUtilities;
import com.BlogSpot.Utilities.JavaScriptUtilities;

public class HomePage extends BasePage{
	ElementUtilities eUtil;
	JavaScriptUtilities js;

	public HomePage(WebDriver driver) {
		super(driver);
		eUtil = new ElementUtilities(driver);
		js = new JavaScriptUtilities(driver);
	}
	public void setName(String userName) {
		WebElement element=eUtil.waitForElementPresence(By.id("name"), 5);
		eUtil.doSendKeys(element, userName);
	}

	
}
