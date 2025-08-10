package com.demoblaze.pages;

import java.util.List;

import org.openqa.selenium.Alert;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class UiUxPage {
	
	 private WebDriver driver;

	    @FindBy(css = ".card.h-100")
	    private List<WebElement> productCards;

	    @FindBy(xpath = "//a[text()='Add to cart']")
	    private List<WebElement> addToCartButtons;

	    @FindBy(id = "login2")
	    private WebElement loginButton;

	    @FindBy(id = "signin2")
	    private WebElement signupButton;

	    public UiUxPage(WebDriver driver) {
	        this.driver = driver;
	        PageFactory.initElements(driver, this);
	    }

	    public boolean areProductCardsAligned() {
	        int xPos = -1;
	        for (WebElement card : productCards) {
	            if (xPos == -1) {
	                xPos = card.getLocation().getY();
	            } else if (Math.abs(card.getLocation().getY() - xPos) > 50) {
	                return false;
	            }
	        }
	        return true;
	    }

	    public boolean areActionButtonsVisibleAndClickable() {
	        try {
	            return loginButton.isDisplayed() && loginButton.isEnabled() &&
	                   signupButton.isDisplayed() && signupButton.isEnabled() &&
	                   !addToCartButtons.isEmpty() && addToCartButtons.get(0).isDisplayed();
	        } catch (Exception e) {
	            return false;
	        }
	    }

	    public boolean isFontConsistent() {
	        String fontFamily = productCards.get(0).getCssValue("font-family");
	        for (WebElement card : productCards) {
	            if (!card.getCssValue("font-family").equals(fontFamily)) {
	                return false;
	            }
	        }
	        return true;
	    }

	    public boolean triggerAndVerifyAlertStyle() {
	        try {
	            addToCartButtons.get(0).click();
	            Alert alert = driver.switchTo().alert();
	            String alertText = alert.getText();
	            alert.accept();
	            return alertText.toLowerCase().contains("added") || alertText.length() > 0;
	        } catch (Exception e) {
	            return false;
	        }
	    }
	    
	    public boolean isHorizontalScrollPresent() {
	        JavascriptExecutor js = (JavascriptExecutor) driver;
	        Long scrollWidth = (Long) js.executeScript("return document.body.scrollWidth;");
	        Long windowWidth = (Long) js.executeScript("return window.innerWidth;");
	        return scrollWidth > windowWidth;
	    }

}
