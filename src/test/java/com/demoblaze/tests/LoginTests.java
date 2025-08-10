package com.demoblaze.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.demoblaze.pages.LoginPage;
import com.demoblaze.utils.BaseTest;

public class LoginTests extends BaseTest {
	
	private LoginPage loginPage;

    @BeforeClass
    public void setupPage() {
        loginPage = new LoginPage(driver);
    }

    @DataProvider(name = "loginData")
    public Object[][] loginData() {
        return new Object[][] {
            {"testuser", "testpass", "valid"},           // Replace with valid creds
            {"testuser", "wrongpass", "invalid"},
            {"", "", "empty"},
            {"user.com", "password", "invalidEmail"}
        };
    }

    @Test(dataProvider = "loginData")
    public void testLoginScenarios(String username, String password, String expectedResult) {
        loginPage.login(username, password);

        switch (expectedResult) {
            case "valid":
                Assert.assertTrue(loginPage.isUserLoggedIn(), "User should be logged in with valid credentials");
                break;
            case "invalid":
                Assert.assertFalse(loginPage.isUserLoggedIn(), "User should NOT log in with invalid password");
                break;
            case "empty":
                Assert.assertFalse(loginPage.isUserLoggedIn(), "User should NOT log in with empty fields");
                break;
            case "invalidEmail":
                Assert.assertFalse(loginPage.isUserLoggedIn(), "User should NOT log in with invalid email format");
                break;
        }

        driver.navigate().refresh(); // Reset state after each test
    }

    @Test
    public void testPasswordFieldMasking() {
        loginPage.openLoginModal();
        Assert.assertTrue(loginPage.isPasswordMasked(), "Password field must be masked");
    }

}
