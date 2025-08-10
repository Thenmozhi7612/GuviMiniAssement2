package com.demoblaze.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.demoblaze.pages.LoginPage;
import com.demoblaze.pages.LogoutPage;
import com.demoblaze.utils.BaseTest;

public class LogoutTests extends BaseTest{
	
	 private LogoutPage logoutPage;
	    private LoginPage loginPage;

	    @BeforeClass
	    public void setupPages() {
	        logoutPage = new LogoutPage(driver);
	        loginPage = new LoginPage(driver);
	    }

	    @Test(priority = 1)
	    public void testLogoutFunctionality() throws InterruptedException {
	        // Login first
	        loginPage.clickLoginLink();
	        loginPage.enterUsername("validUser"); // replace with actual username
	        loginPage.enterPassword("validPass"); // replace with actual password
	        loginPage.clickLoginButton();

	        Thread.sleep(2000); // Wait for login to reflect

	        Assert.assertTrue(logoutPage.isUserLoggedIn(), "User should be logged in before logout.");

	        // Perform logout
	        logoutPage.logout();
	        Thread.sleep(1000); // Allow UI to update

	        // Verify logout
	        Assert.assertTrue(logoutPage.isLoggedOut(), "User should be logged out and login button visible.");
	    }

}
