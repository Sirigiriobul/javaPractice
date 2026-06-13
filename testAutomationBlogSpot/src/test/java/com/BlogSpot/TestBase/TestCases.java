package com.BlogSpot.TestBase;

import org.testng.annotations.Test;

import com.BlogSpot.AppConsonants.AppConsonants;
import com.BlogSpot.PageObjects.HomePage;
import com.BlogSpot.Utilities.ExcelUtility;


public class TestCases extends BaseClass {

		public ExcelUtility excelUtil;
		
		public TestCases() {
			excelUtil = new ExcelUtility(AppConsonants.EMBEBBED_EXCEL);
		}
		
		@Test(priority=1)
		public void navigateHomepage() {
			HomePage.setName("ABCD");
		}

}
