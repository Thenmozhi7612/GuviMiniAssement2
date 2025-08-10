package com.demoblaze.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.demoblaze.pages.CartPage;
import com.demoblaze.pages.OrderPage;
import com.demoblaze.pages.ProductPage;
import com.demoblaze.utils.BaseTest;

public class OrderTests extends BaseTest{
	
		private ProductPage productPage;
	    private CartPage cartPage;
	    private OrderPage orderPage;

	    @BeforeClass
	    public void setupPages() {
	        productPage = new ProductPage(driver);
	        cartPage = new CartPage(driver);
	        orderPage = new OrderPage(driver);
	    }

	    @BeforeMethod
	    public void addItemToCartBeforeEachOrder() {
	        productPage.selectProductByName("Samsung galaxy s6");
	        productPage.clickAddToCart();
	        productPage.getAlertTextAndAccept();
	        productPage.navigateToHome();
	    }

	    @Test(priority = 1)
	    public void testPlaceOrderWithValidDetails() {
	        orderPage.openCart();
	        orderPage.clickPlaceOrder();
	        orderPage.fillOrderForm("John Doe", "USA", "New York", "123456789", "12", "2025");
	        orderPage.clickPurchase();

	        Assert.assertTrue(orderPage.isConfirmationDisplayed(), "Confirmation popup should be visible");
	        Assert.assertTrue(orderPage.getConfirmationTitle().contains("Thank you"), "Should say 'Thank you'");
	        Assert.assertTrue(orderPage.getConfirmationDetails().contains("Id"), "Confirmation should contain order Id");
	        Assert.assertTrue(orderPage.getConfirmationDetails().contains("Amount"), "Confirmation should contain amount");

	        orderPage.clickOK();
	    }

	    @Test(priority = 2)
	    public void testPlaceOrderWithEmptyForm() {
	        orderPage.openCart();
	        orderPage.clickPlaceOrder();
	        orderPage.clearOrderForm();
	        orderPage.clickPurchase();

	        // Check if confirmation is NOT displayed
	        Assert.assertFalse(orderPage.isConfirmationDisplayed(), "Order should not be placed with empty fields");

	        // Optional: you can check for alert popup or manual validation
	    }

	    @Test(priority = 3)
	    public void testVerifyConfirmationPopup() {
	        orderPage.openCart();
	        orderPage.clickPlaceOrder();
	        orderPage.fillOrderForm("Alice", "India", "Chennai", "654321", "11", "2024");
	        orderPage.clickPurchase();

	        String title = orderPage.getConfirmationTitle();
	        String details = orderPage.getConfirmationDetails();

	        Assert.assertEquals(title, "Thank you for your purchase!");
	        Assert.assertTrue(details.contains("Id"));
	        Assert.assertTrue(details.contains("Amount"));

	        System.out.println("Order Confirmation Details:\n" + details);
	        orderPage.clickOK();
	    }

}
