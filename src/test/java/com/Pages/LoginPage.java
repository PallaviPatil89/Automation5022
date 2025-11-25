package com.Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class LoginPage {

	private WebDriver driver;

	public LoginPage(WebDriver driver) {

		this.driver = driver;
		// call initElements()
		PageFactory.initElements(driver, this);
	}

	// username
	@FindBy(name = "username")
	private WebElement userName;

	// password
	@FindBy(xpath = "//input[@type='password']")
	private WebElement passWord;

	// Login
	@FindBy(xpath = "//button[@type='submit']")
	private WebElement login;

	public void verifyLogin(String uname, String pwd) throws InterruptedException {
		userName.sendKeys(uname);
		passWord.sendKeys(pwd);
		login.submit();
		Thread.sleep(5000);
		String expUrl = "https://opensource-demo.orangehrmlive.com/web/index.php/dashboard/index";
		Assert.assertEquals(driver.getCurrentUrl(), expUrl, "URL mismatch-Login failed!");
		System.out.println("Login successful!");
	}

	public void verifyTitle() {
		String actitle = driver.getTitle();
		Assert.assertTrue(actitle.contains("OrangeHRM"), "Title not matched");

	}

}
