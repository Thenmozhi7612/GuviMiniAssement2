package com.demoblaze.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class NavigationPage {
	
	 private WebDriver driver;

	    @FindBy(linkText = "Home")
	    private WebElement homeLink;

	    @FindBy(linkText = "Cart")
	    private WebElement cartLink;

	    @FindBy(linkText = "Contact")
	    private WebElement contactLink;

	    @FindBy(id = "contcarousal")
	    private WebElement homeCarousel;

	    @FindBy(xpath = "//h2[text()='Products']")
	    private WebElement productsHeader;

	    @FindBy(id = "tbodyid")
	    private WebElement productList;

	    @FindBy(xpath = "//h2[text()='Contact']")
	    private WebElement contactHeader;

	    public NavigationPage(WebDriver driver) {
	        this.driver = driver;
	        PageFactory.initElements(driver, this);
	    }

	    public void clickHome() {
	        homeLink.click();
	    }

	    public void clickCart() {
	        cartLink.click();
	    }

	    public void clickContact() {
	        contactLink.click();
	    }

	    public boolean isHomePageVisible() {
	        try {
	            return homeCarousel.isDisplayed() || productsHeader.isDisplayed();
	        } catch (Exception e) {
	            return false;
	        }
	    }

	    public boolean isCartPageVisible() {
	        try {
	            return driver.getCurrentUrl().contains("cart");
	        } catch (Exception e) {
	            return false;
	        }
	    }

	    public boolean isContactPageVisible() {
	        try {
	            return contactHeader.isDisplayed();
	        } catch (Exception e) {
	            return false;
	        }
	    }

	    public boolean isProductListVisible() {
	        try {
	            return productList.isDisplayed();
	        } catch (Exception e) {
	            return false;
	        }
	    }

}
