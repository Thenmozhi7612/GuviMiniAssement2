package com.demoblaze.tests;

import java.util.List;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.demoblaze.pages.ProductBrowsingPage;
import com.demoblaze.utils.BaseTest;

public class ProductBrowsingTests extends BaseTest{
	
	 private ProductBrowsingPage browsingPage;

	    @BeforeClass
	    public void setup() {
	        browsingPage = new ProductBrowsingPage(driver);
	    }

	    @Test(priority = 1)
	    public void testBrowsePhonesCategory() {
	        browsingPage.selectCategory("phones");
	        List<String> titles = browsingPage.getVisibleProductTitles();
	        Assert.assertFalse(titles.isEmpty(), "Phones category should display products.");
	        System.out.println("Phones: " + titles);
	    }

	    @Test(priority = 2)
	    public void testBrowseLaptopsCategory() {
	        browsingPage.selectCategory("laptops");
	        List<String> titles = browsingPage.getVisibleProductTitles();
	        Assert.assertFalse(titles.isEmpty(), "Laptops category should display products.");
	        System.out.println("Laptops: " + titles);
	    }

	    @Test(priority = 3)
	    public void testBrowseMonitorsCategory() {
	        browsingPage.selectCategory("monitors");
	        List<String> titles = browsingPage.getVisibleProductTitles();
	        Assert.assertFalse(titles.isEmpty(), "Monitors category should display products.");
	        System.out.println("Monitors: " + titles);
	    }

	    @Test(priority = 4)
	    public void testViewProductDetails() {
	        browsingPage.selectCategory("phones");
	        List<String> titles = browsingPage.getVisibleProductTitles();
	        Assert.assertFalse(titles.isEmpty(), "Phones category should display products.");

	        String selectedProduct = titles.get(0);
	        browsingPage.clickFirstProduct();

	        Assert.assertTrue(browsingPage.isProductDetailPageDisplayed(), "Product detail page should be visible.");
	        Assert.assertEquals(browsingPage.getDetailTitle(), selectedProduct, "Product title should match.");
	        Assert.assertFalse(browsingPage.getDetailDescription().isEmpty(), "Product description should be visible.");
	        Assert.assertTrue(browsingPage.getDetailPrice().contains("$"), "Price should be shown in dollars.");
	    }

}
