package com.Pages;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class AdminPage {
	private WebDriver driver;

	public AdminPage(WebDriver driver) {

		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	// All Options
	@FindBy(xpath = "//*[@id=\"app\"]/div[1]/div[1]/aside/nav/div[2]/ul/li")
	List<WebElement> allOptions;

	// Admin Option
	@FindBy(xpath = "//*[@id=\"app\"]/div[1]/div[1]/aside/nav/div[2]/ul/li[1]/a")
	WebElement eleAdmin;

	// Username
	@FindBy(xpath = "//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div[1]/div[2]/form/div[1]/div/div[1]/div/div[2]/input")
	WebElement eleUname;

	// Search Button
	@FindBy(xpath = "//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div[1]/div[2]/form/div[2]/button[2]")
	WebElement searchbtn;

	// total record
	@FindBy(xpath = "//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div[2]/div[2]/div/span")
	WebElement eleRecord;

	// ByUserRole
	@FindBy(xpath = "//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div[1]/div[2]/form/div[1]/div/div[2]/div/div[2]/div/div/div[2]/i")
	WebElement drpUserRole;

	// AdminRole

	@FindBy(xpath = "//div[@role='listbox']//span[text()='Admin']")
	WebElement adminRole;

	// ByUserStatus
	@FindBy(xpath = "//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div[1]/div[2]/form/div[1]/div/div[4]/div/div[2]/div/div/div[1]")
	WebElement userStatus;

	// Enabled
	@FindBy(xpath = "//div[@role='listbox']//span[text()='Enabled']")
	WebElement enableOption;

	// Disabled
	@FindBy(xpath = "//div[@role='listbox']//span[text()='Disabled']")
	WebElement disableOption;

	public void verifyOptionCount() throws InterruptedException {
		int cnt = allOptions.size();

		Assert.assertEquals(cnt, 12, "Count not matched!");
		System.out.println("Left side menu count is:" + cnt);

		for (WebElement l : allOptions) {
			System.out.println(l.getText());
		}

		Thread.sleep(2000);
	}

	// click on admin
	public void clickAdmin() {

		eleAdmin.click();
	}

	// Search by username
	public void searchByUname() throws InterruptedException {

		eleUname.sendKeys("Admin");
		searchbtn.click();
		Thread.sleep(5000);
		System.out.println("Total number of records for Admin username:" + eleRecord.getText());
	}

	// Search by user role
	public void searchByRole() throws InterruptedException {
		drpUserRole.click();
		adminRole.click();
		searchbtn.click();
		Thread.sleep(5000);
		System.out.println("Total number of records for Admin user role:" + eleRecord.getText());
		Thread.sleep(2000);
	}

	// Search by user enable status
	public void searchByEnableStatus() throws InterruptedException {
		userStatus.click();
		enableOption.click();
		searchbtn.click();
		Thread.sleep(5000);
		System.out.println("Total number of records for enabled status:" + eleRecord.getText());

	}

	// Search by user disable status
	public void searchByDisableStatus() throws InterruptedException {
		userStatus.click();
		disableOption.click();
		searchbtn.click();
		Thread.sleep(5000);
		System.out.println("Total number of records for disabled status:" + eleRecord.getText());

	}

}
