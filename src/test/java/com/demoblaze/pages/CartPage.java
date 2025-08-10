package com.demoblaze.pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CartPage {

	private WebDriver driver;

    @FindBy(id = "cartur")
    private WebElement cartLink;

    public CartPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void openCart() {
        cartLink.click();
    }

    public boolean isProductInCart(String productName) {
        List<WebElement> rows = driver.findElements(By.cssSelector("#tbodyid > tr"));
        for (WebElement row : rows) {
            if (row.getText().contains(productName)) {
                return true;
            }
        }
        return false;
    }

    public void deleteProduct(String productName) {
        List<WebElement> rows = driver.findElements(By.cssSelector("#tbodyid > tr"));
        for (WebElement row : rows) {
            if (row.getText().contains(productName)) {
                row.findElement(By.linkText("Delete")).click();
                break;
            }
        }
    }

    public int getTotalPrice() {
        String totalText = driver.findElement(By.id("totalp")).getText();
        return Integer.parseInt(totalText.trim());
    }

    public int getItemCount() {
        return driver.findElements(By.cssSelector("#tbodyid > tr")).size();
    }
	
}
