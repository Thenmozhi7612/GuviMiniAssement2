package com.demoblaze.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.demoblaze.pages.SignupPage;
import com.demoblaze.utils.BaseTest;

public class SignupTests extends BaseTest {
	
	private SignupPage signUpPage;

    @BeforeClass
    public void initPage() {
    	 signUpPage=new SignupPage(driver);
    }

    @DataProvider(name = "signUpData")
    public Object[][] getSignUpData() {
        return new Object[][] {
            {"user" + System.currentTimeMillis(), "pass123", "success"},       // Unique
            {"testuser", "pass123", "exists"},                                 // Existing username
            {"", "", "empty"}                                                  // Empty fields
        };
    }

    @Test(dataProvider = "signUpData")
    public void testSignUpScenarios(String username, String password, String expected) {
    	signUpPage.signUp(username, password);
        String alertText = signUpPage.getAlertTextAndAccept();

        switch (expected) {
            case "success":
                Assert.assertEquals(alertText, "Sign up successful.", "Expected success message.");
                break;
            case "exists":
                Assert.assertEquals(alertText, "This user already exists.", "Expected existing user message.");
                break;
            case "empty":
                Assert.assertTrue(alertText.toLowerCase().contains("fill"), "Expected alert for empty fields.");
                break;
        }

        driver.navigate().refresh(); // Reset state
    }

}
