package com.BStack.Tests;

import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CheckoutPageTest extends BaseTest {
	
	@Test(priority=7)
	//@Test
	public void validCheckOut() throws InterruptedException {
		
		lp.clickOnSignIn();
		lp.verifyValidLogin();
		
		product.addSingleItem(0);
	//	product.openCart();
		//cart.openCart();
		cart.clickCheckOut();
		
		chkpage.fillDetails();
		chkpage.clickSubmit();
		Assert.assertTrue(chkpage.isOrderSuccess(), "Order not placed successfully");
	}
}
