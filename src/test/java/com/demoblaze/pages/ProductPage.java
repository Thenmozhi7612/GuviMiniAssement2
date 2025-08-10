package com.demoblaze.pages;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.NoAlertPresentException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

public class ProductPage {

	 private WebDriver driver;

	    public ProductPage(WebDriver driver) {
	        this.driver = driver;
	        PageFactory.initElements(driver, this);
	    }

	    public void selectProductByName(String productName) {
	        driver.findElement(By.linkText(productName)).click();
	    }

	    public void clickAddToCart() {
	        WebElement addToCart = driver.findElement(By.linkText("Add to cart"));
	        addToCart.click();
	    }

	    public String getAlertTextAndAccept() {
	        Alert alert = waitForAlert();
	        String message = alert.getText();
	        alert.accept();
	        return message;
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

	    public void navigateToHome() {
	        driver.findElement(By.cssSelector("a.navbar-brand")).click(); // Logo link
	    }
}
