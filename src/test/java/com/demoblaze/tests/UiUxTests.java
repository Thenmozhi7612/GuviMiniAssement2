package com.demoblaze.tests;

import org.openqa.selenium.Dimension;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.demoblaze.pages.UiUxPage;
import com.demoblaze.utils.BaseTest;



public class UiUxTests extends BaseTest{
	
	 @Test(priority = 1)
	    public void testProductTileAlignment() {
	        UiUxPage uiux = new UiUxPage(driver);
	        Assert.assertTrue(uiux.areProductCardsAligned(), "Product cards are not properly aligned.");
	    }

	    @Test(priority = 2)
	    public void testActionButtonsVisibility() {
	    	 UiUxPage uiux = new UiUxPage(driver);
	        Assert.assertTrue(uiux.areActionButtonsVisibleAndClickable(), "Action buttons are not visible or clickable.");
	    }

	    @Test(priority = 3)
	    public void testFontConsistency() {
	    	 UiUxPage uiux = new UiUxPage(driver);
	        Assert.assertTrue(uiux.isFontConsistent(), "Font style is not consistent across product tiles.");
	    }

	    @Test(priority = 4)
	    public void testAlertStyling() {
	    	 UiUxPage uiux = new UiUxPage(driver);
	        Assert.assertTrue(uiux.triggerAndVerifyAlertStyle(), "Alert styling or text is not correct.");
	    }

	    @Test(priority = 5)
	    public void testResponsiveDesignNoHorizontalScroll() {
	        // Resize window to mobile screen size (e.g., iPhone X)
	        driver.manage().window().setSize(new Dimension(375, 812)); // width, height
	        UiUxPage uiux = new UiUxPage(driver);
	        Assert.assertFalse(uiux.isHorizontalScrollPresent(), "Horizontal scrolling is present. Page is not fully responsive.");
	    }
}
