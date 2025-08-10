package com.demoblaze.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.demoblaze.pages.CartPage;
import com.demoblaze.pages.LoginPage;
import com.demoblaze.pages.NavigationPage;
import com.demoblaze.pages.ProductPage;
import com.demoblaze.utils.BaseTest;

public class NavigationTests extends BaseTest{
	
	 private NavigationPage navPage;
	 private ProductPage productPage;
	    private CartPage cartPage;
	    private LoginPage loginPage;

	    @BeforeClass
	    public void setup() {
	    	ProductPage productPage;
	         CartPage cartPage;
	         LoginPage loginPage;
	        navPage = new NavigationPage(driver);
	    }

	    @Test(priority = 1)
	    public void testHomeNavigation() {
	        navPage.clickHome();
	        Assert.assertTrue(navPage.isHomePageVisible(), "Home page should be visible with product listings.");
	        Assert.assertTrue(navPage.isProductListVisible(), "Product list should be visible on homepage.");
	    }

	    @Test(priority = 2)
	    public void testNavigateToCart() {
	        navPage.clickCart();
	        Assert.assertTrue(navPage.isCartPageVisible(), "User should be on the cart page.");
	    }

	    @Test(priority = 3)
	    public void testNavigateToContact() {
	        navPage.clickContact();
	        Assert.assertTrue(navPage.isContactPageVisible(), "Contact section should be visible.");
	    }

}
