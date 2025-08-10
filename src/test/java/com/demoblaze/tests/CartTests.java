package com.demoblaze.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.demoblaze.pages.CartPage;
import com.demoblaze.pages.ProductPage;
import com.demoblaze.utils.BaseTest;

public class CartTests extends BaseTest{
	
	private ProductPage productPage;
    private CartPage cartPage;

    @BeforeClass
    public void setupPages() {
        productPage = new ProductPage(driver);
        cartPage = new CartPage(driver);
    }

    @Test(priority = 1)
    public void testAddProductToCart() {
        productPage.selectProductByName("Samsung galaxy s6");
        productPage.clickAddToCart();
        String alertText = productPage.getAlertTextAndAccept();
        Assert.assertEquals(alertText, "Product added.");
        productPage.navigateToHome();
    }

    @Test(priority = 2)
    public void testViewCartWithProduct() {
        cartPage.openCart();
        Assert.assertTrue(cartPage.isProductInCart("Samsung galaxy s6"), "Product should be in cart");
    }

    @Test(priority = 3)
    public void testDeleteProductFromCart() {
        cartPage.deleteProduct("Samsung galaxy s6");
        try { Thread.sleep(2000); } catch (InterruptedException e) {}
        Assert.assertFalse(cartPage.isProductInCart("Samsung galaxy s6"), "Product should be removed");
    }

    @Test(priority = 4)
    public void testAddMultipleProductsAndVerifyTotal() {
    	
        String[] products = {"Nokia lumia 1520", "Sony xperia z5"};

        for (String product : products) {
            productPage.selectProductByName(product);
            productPage.clickAddToCart();
            String alertText = productPage.getAlertTextAndAccept();
            Assert.assertEquals(alertText, "Product added.");
            productPage.navigateToHome();
        }

        cartPage.openCart();
        for (String product : products) {
            Assert.assertTrue(cartPage.isProductInCart(product), "Product should be in cart: " + product);
        }

        Assert.assertEquals(cartPage.getItemCount(), products.length, "Item count should match");
        Assert.assertTrue(cartPage.getTotalPrice() > 0, "Total price should be calculated");
    }

}
