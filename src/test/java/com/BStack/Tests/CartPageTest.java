package com.BStack.Tests;

import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CartPageTest extends BaseTest {
	
	@Test(priority=6)
    public void removeItem() throws InterruptedException {
		 
		product.addMultipleItems(3);
		cart.openCart();
		cart.removeFirstItem();
		Thread.sleep(2000);
		Assert.assertEquals(cart.getCartCount(), "2","Item not removed");
	}
	 
	 @Test(priority=8)
	 public void checkoutWithoutItems()
	 {
		 cart.openCart();
		// EXPECTATION 1: Cart should be empty
		 Assert.assertTrue(cart.isCartEmpty(),"Cart is not empty!");
		 
		// EXPECTATION 2: Checkout button should be disabled		
	    Assert.assertFalse(cart.isCheckoutEnabled(), "Checkout button should NOT be displayed when the cart is empty!");
	 }
	

}
