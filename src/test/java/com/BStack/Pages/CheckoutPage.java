package com.BStack.Pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.BStack.Utils.WaitUtils;

public class CheckoutPage {
WebDriver driver;
	
	public CheckoutPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
		
	}

	@FindBy(id="firstNameInput")
	WebElement firstName;
	
	@FindBy(id="lastNameInput")
	WebElement lastName ;
	
	@FindBy(id="addressLine1Input")
	WebElement address;
	
	@FindBy(id="provinceInput")
	WebElement state ;
	
	@FindBy(id="postCodeInput")
	WebElement postCode;
	
	@FindBy(id="checkout-shipping-continue")
	WebElement submitBtn;
	
	@FindBy(id="confirmation-message")
	WebElement confirmMsg;
	
//	@FindBy()
	//WebElement ;
	
	public void fillDetails() {
		firstName.sendKeys("Pallavi");
		lastName.sendKeys("Patil");
		address.sendKeys("Pune");
		state.sendKeys("Maharashtra");
		postCode.sendKeys("411033");
	}
	
	public void clickSubmit() {
		submitBtn.click();
	}
	
	public boolean isOrderSuccess() {
		
		WaitUtils.waitForVisible(driver, confirmMsg, 10);
		
		return confirmMsg.isDisplayed();
	}
}
