package com.TestCases;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.*;

import com.Pages.LoginPage;
import com.Pages.AdminPage;

public class BaseTest {

	public WebDriver driver;
	public LoginPage lp;
	public AdminPage ap;

	// @BeforeMethod
	@BeforeTest
	public void setUp() {
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--lang=en"); // Force English language
		driver = new ChromeDriver(options);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/dashboard/index");
		lp = new LoginPage(driver);
		ap = new AdminPage(driver);
		
	}

//	@AfterMethod
	@AfterTest
	public void tearDown() {

		driver.quit();
	}

}
