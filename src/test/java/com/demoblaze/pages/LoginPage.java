package com.demoblaze.pages;

import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	
		WebDriver driver;

	    @FindBy(id = "login2")
	    private WebElement loginLink;

	    @FindBy(id = "loginusername")
	    private WebElement usernameInput;

	    @FindBy(id = "loginpassword")
	    private WebElement passwordInput;

	    @FindBy(css = "#logInModal .btn-primary")
	    private WebElement loginButton;

	    @FindBy(id = "loginusername")
	    private WebElement usernameField;

	    @FindBy(id = "loginpassword")
	    private WebElement passwordField;

	    @FindBy(xpath = "//button[text()='Log in']")
	    private WebElement loginSubmit;

	    @FindBy(id = "nameofuser")
	    private WebElement welcomeText;

	    @FindBy(id = "nameofuser")
	    private WebElement loggedInUser;

	    public LoginPage(WebDriver driver) {
	        this.driver = driver;
	        PageFactory.initElements(driver, this);
	    }

	    public void openLoginModal() {
	        loginLink.click();
	        waitForElementVisible(usernameInput);
	    }

	    public void login(String username, String password) {
	        openLoginModal();
	        usernameInput.clear();
	        passwordInput.clear();
	        usernameInput.sendKeys(username);
	        passwordInput.sendKeys(password);
	        loginButton.click();
	    }
	    
	    public void clickLoginLink() { loginLink.click(); }
	    
	    
	    public void enterUsername(String username) {
	        usernameField.clear();
	        usernameField.sendKeys(username);
	    }

	    // Enters the password into login modal
	    public void enterPassword(String password) {
	        passwordField.clear();
	        passwordField.sendKeys(password);
	    }

	    // Clicks the login button in modal
	    public void clickLoginButton() {
	        loginSubmit.click();
	    }

	    // Checks if the welcome user message is displayed
	    public boolean isUserLoggedIn() {
	        try {
	            return welcomeText.isDisplayed();
	        } catch (NoSuchElementException e) {
	            return false;
	        }
	    }

	    // Returns the welcome text (e.g., "Welcome testuser")
	    public String getWelcomeText() {
	        return welcomeText.getText();
	    }
	    

	    public boolean isPasswordMasked() {
	        return passwordInput.getAttribute("type").equals("password");
	    }

	    private void waitForElementVisible(WebElement element) {
	        try {
	            for (int i = 0; i < 10; i++) {
	                if (element.isDisplayed()) return;
	                Thread.sleep(500);
	            }
	        } catch (Exception e) {
	            // Ignore
	        }
	    }

}
