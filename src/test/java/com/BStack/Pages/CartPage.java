package com.BStack.Pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.BStack.Utils.WaitUtils;

//import com.bStack.Utils.WaitUtils;

public class CartPage {

	WebDriver driver;

	public CartPage(WebDriver driver) {

		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(className = "bag__quantity")
	WebElement cartCount;

	@FindBy(className = "shelf-item__del")
	List<WebElement> removeButtons;

	@FindBy(xpath = "//div[text()=\"Checkout\"]")
	WebElement checkOutBtn;

	@FindBy(css = ".bag--float-cart-closed")
	WebElement cartIcon;

	private By checkoutBtnLocator = By.xpath("//div[text()='Checkout']");

	public void openCart() {

		WaitUtils.waitForVisible(driver, cartIcon, 20);
		WaitUtils.waitForClickable(driver, cartIcon, 30);
		cartIcon.click();

	}

	public boolean isCartEmpty() {
		try {
			String count = cartCount.getText().trim();

			if (count.isEmpty()) {
				return true; // No badge → empty cart
			}

			return Integer.parseInt(count) == 0;
		} catch (Exception e) {
			return true; // element is missing → empty cart
		}
	}

	public String getCartCount() {
		return cartCount.getText();
	}

	public void removeFirstItem() throws InterruptedException {

		removeButtons.get(0).click();

		System.out.println("Cartcount:" + cartCount.getText());
		Thread.sleep(2000);
	}

	public void clickCheckOut() {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView(true);", checkOutBtn);

		WaitUtils.waitForClickable(driver, checkOutBtn, 10);

		js.executeScript("arguments[0].click();", checkOutBtn);
		checkOutBtn.click();
	}

	public boolean isCheckoutEnabled() {

		List<WebElement> list = driver.findElements(checkoutBtnLocator);

        if (list.isEmpty()) {
            return false; // checkout button not present in DOM
        }

        try {
            return list.get(0).isDisplayed();
        } catch (StaleElementReferenceException e) {
            return false;
        }
    }

}
