package com.demoblaze.pages;

import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class OrderPage {
	
	  private WebDriver driver;

	    @FindBy(css = "#cartur")
	    private WebElement cartLink;

	    @FindBy(css = "button.btn-success")
	    private WebElement placeOrderButton;

	    @FindBy(id = "name")
	    private WebElement nameField;

	    @FindBy(id = "country")
	    private WebElement countryField;

	    @FindBy(id = "city")
	    private WebElement cityField;

	    @FindBy(id = "card")
	    private WebElement cardField;

	    @FindBy(id = "month")
	    private WebElement monthField;

	    @FindBy(id = "year")
	    private WebElement yearField;

	    @FindBy(xpath = "//button[text()='Purchase']")
	    private WebElement purchaseButton;

	    @FindBy(css = ".sweet-alert.showSweetAlert.visible")
	    private WebElement confirmationDialog;

	    @FindBy(css = ".sweet-alert.showSweetAlert.visible h2")
	    private WebElement confirmationTitle;

	    @FindBy(css = ".sweet-alert.showSweetAlert.visible p")
	    private WebElement confirmationDetails;

	    @FindBy(xpath = "//button[text()='OK']")
	    private WebElement okButton;

	    public OrderPage(WebDriver driver) {
	        this.driver = driver;
	        PageFactory.initElements(driver, this);
	    }

	    public void openCart() {
	        cartLink.click();
	    }

	    public void clickPlaceOrder() {
	        placeOrderButton.click();
	    }

	    public void fillOrderForm(String name, String country, String city, String card, String month, String year) {
	        nameField.sendKeys(name);
	        countryField.sendKeys(country);
	        cityField.sendKeys(city);
	        cardField.sendKeys(card);
	        monthField.sendKeys(month);
	        yearField.sendKeys(year);
	    }

	    public void clickPurchase() {
	        purchaseButton.click();
	    }

	    public boolean isConfirmationDisplayed() {
	        try {
	            return confirmationDialog.isDisplayed();
	        } catch (NoSuchElementException e) {
	            return false;
	        }
	    }

	    public String getConfirmationTitle() {
	        return confirmationTitle.getText();
	    }

	    public String getConfirmationDetails() {
	        return confirmationDetails.getText();
	    }

	    public void clickOK() {
	        okButton.click();
	    }

	    public void clearOrderForm() {
	        nameField.clear();
	        countryField.clear();
	        cityField.clear();
	        cardField.clear();
	        monthField.clear();
	        yearField.clear();
	    }

}
