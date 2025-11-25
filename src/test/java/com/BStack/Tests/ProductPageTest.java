package com.BStack.Tests;

import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ProductPageTest extends BaseTest {

	//Add single item to cart
	@Test(priority = 4)
	public void addSingleProduct() throws InterruptedException {

		product.addSingleItem(0);

	}

	//Add multiple items to cart and verify cart count
	@Test(priority = 5)
	public void addMultipleProduct() throws InterruptedException {

		product.addMultipleItems(3);
		
		// fetch cart count
	    int actualCartCount = product.getCartCount();

	    // verify
	    Assert.assertEquals(actualCartCount,3,"Cart count mismatch after adding multiple items!");
	}

}
