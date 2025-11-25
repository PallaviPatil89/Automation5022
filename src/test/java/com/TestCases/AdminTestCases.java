package com.TestCases;

import org.testng.annotations.Test;
import org.testng.annotations.Test;

import com.TestCases.BaseTest;

public class AdminTestCases extends BaseTest {

	@Test(priority = 1)
	public void verifyTitle() {

		lp.verifyTitle();

	}

	@Test(priority = 2)
	public void verifyAdminLogin() throws InterruptedException {

		lp.verifyLogin("admin", "admin123");

	}
	
	//Test case to get all 12 options from the left side menu and print the count
	@Test(priority = 3)
	public void printCountAndAdminClick() throws InterruptedException {

		Thread.sleep(2000); // simulate wait
		ap.verifyOptionCount();
		ap.clickAdmin();

	}

	//test case for search For Existing Employee search ByUserName()
	@Test(priority = 4)
	public void searchByUsername() throws InterruptedException {
		ap.searchByUname();
		driver.navigate().refresh();
	}

	//test case for search For Existing Employee search ByUserRole()
	@Test(priority = 5)
	public void searchByUserRole() throws InterruptedException {
		ap.searchByRole();
		driver.navigate().refresh();
	}

	//test case for search For Existing Employee search ByUserStatus()
	@Test(priority = 6)
	public void searchByUserStatus() throws InterruptedException {
		ap.searchByEnableStatus();
		driver.navigate().refresh();

		ap.searchByDisableStatus();
		driver.navigate().refresh();
	}
}
