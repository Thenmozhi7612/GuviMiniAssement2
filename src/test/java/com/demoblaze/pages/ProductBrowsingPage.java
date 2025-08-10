package com.demoblaze.pages;

import java.util.List;
import java.util.stream.Collectors;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProductBrowsingPage {
	
	private WebDriver driver;

    @FindBy(linkText = "Phones")
    private WebElement phonesCategory;

    @FindBy(linkText = "Laptops")
    private WebElement laptopsCategory;

    @FindBy(linkText = "Monitors")
    private WebElement monitorsCategory;

    @FindBy(css = ".card-title")
    private List<WebElement> productTitles;

    @FindBy(css = ".card-block .card-title")
    private WebElement detailTitle;

    @FindBy(css = ".card-block .card-text")
    private WebElement detailDescription;

    @FindBy(css = ".price-container")
    private WebElement detailPrice;

    @FindBy(css = ".card-img-top")
    private List<WebElement> productImages;

    public ProductBrowsingPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void selectCategory(String category) {
        switch (category.toLowerCase()) {
            case "phones":
                phonesCategory.click();
                break;
            case "laptops":
                laptopsCategory.click();
                break;
            case "monitors":
                monitorsCategory.click();
                break;
            default:
                throw new IllegalArgumentException("Invalid category: " + category);
        }
    }

    public List<String> getVisibleProductTitles() {
        return productTitles.stream().map(WebElement::getText).collect(Collectors.toList());
    }

    public void clickFirstProduct() {
        if (!productTitles.isEmpty()) {
            productTitles.get(0).click();
        }
    }

    public boolean isProductDetailPageDisplayed() {
        try {
            return detailTitle.isDisplayed() && detailDescription.isDisplayed() && detailPrice.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public String getDetailTitle() {
        return detailTitle.getText();
    }

    public String getDetailDescription() {
        return detailDescription.getText();
    }

    public String getDetailPrice() {
        return detailPrice.getText();
    }

}
