package com.demoblaze.pages;

import org.openqa.selenium.Alert;
import org.openqa.selenium.NoAlertPresentException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SignupPage {
	
	private WebDriver driver;

    @FindBy(id = "signin2")
    private WebElement signUpLink;

    @FindBy(id = "sign-username")
    private WebElement usernameInput;

    @FindBy(id = "sign-password")
    private WebElement passwordInput;

    @FindBy(css = "#signInModal .btn-primary")
    private WebElement signUpButton;

    public SignupPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void openSignUpModal() {
        signUpLink.click();
        waitForElement(usernameInput);
    }

    public void signUp(String username, String password) {
        openSignUpModal();
        usernameInput.clear();
        passwordInput.clear();
        usernameInput.sendKeys(username);
        passwordInput.sendKeys(password);
        signUpButton.click();
    }

    public String getAlertTextAndAccept() {
        try {
            Alert alert = waitForAlert();
            String message = alert.getText();
            alert.accept();
            return message;
        } catch (NoAlertPresentException e) {
            return null;
        }
    }

    private void waitForElement(WebElement element) {
        for (int i = 0; i < 10; i++) {
            if (element.isDisplayed()) return;
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                // ignore
            }
        }
    }

    private Alert waitForAlert() {
        for (int i = 0; i < 10; i++) {
            try {
                return driver.switchTo().alert();
            } catch (NoAlertPresentException e) {
                try {
                    Thread.sleep(500);
                } catch (InterruptedException ignored) {}
            }
        }
        throw new NoAlertPresentException();
    }

}
