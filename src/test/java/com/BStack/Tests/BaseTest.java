package com.BStack.Tests;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;
//import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.BStack.Pages.CartPage;
import com.BStack.Pages.CheckoutPage;
import com.BStack.Pages.LoginPage;
import com.BStack.Pages.ProductPage;

public class BaseTest {
	
	public WebDriver driver;
	LoginPage lp;
	ProductPage product;
	CartPage cart;
	CheckoutPage chkpage;
	
	@BeforeMethod
	@Test
	public void setUp() {
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://bstackdemo.com/");
	    product=new ProductPage(driver);
		lp=new LoginPage(driver);
		cart=new CartPage(driver);
		chkpage=new CheckoutPage(driver);
		
		
	}
	
	@AfterMethod
	@Test
	public void tearDown() {
	
		 driver.quit();
		
	}


}
