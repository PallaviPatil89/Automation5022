package com.BStack.Pages;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.BStack.Utils.WaitUtils;

//import com.bStack.Utils.WaitUtils;

public class ProductPage {
	private WebDriver driver;

	public ProductPage(WebDriver driver) {

		this.driver = driver;
		PageFactory.initElements(driver, this);

	}

	// All Add To Cart buttons
	@FindBy(xpath = "//div[@class=\"shelf-item__buy-btn\"]")
	List<WebElement> addToCartButtons;

	// cart count
	@FindBy(className = "bag__quantity")
	WebElement cartCount;

	@FindBy(className = "float-cart__close-btn")
	WebElement closeCartButton;

	@FindBy(css = ".bag--float-cart-closed")
	WebElement cartIcon;

	public void addSingleItem(int index) throws InterruptedException {
		addToCartButtons.get(index).click();
		if (closeCartButton.isDisplayed()) {
			//closeCartButton.click();
		}
		Thread.sleep(2000);
	}

	public void addMultipleItems(int count) throws InterruptedException {
		{
			for (int i = 0; i < count; i++) {
				addToCartButtons.get(i).click();
				Thread.sleep(2000);

				if (closeCartButton.isDisplayed()) {
					closeCartButton.click();
				}
				Thread.sleep(2000);
			}
		}
	}

	public void openCart() {

		WaitUtils.waitForVisible(driver, cartIcon, 20);
		WaitUtils.waitForClickable(driver, cartIcon, 30);
		cartIcon.click();

	}

	public int getCartCount() {
		return Integer.parseInt(cartCount.getText());
	}

}
