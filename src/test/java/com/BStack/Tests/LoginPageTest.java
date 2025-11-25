package com.BStack.Tests;

import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginPageTest extends BaseTest {

	  @Test(priority=1, groups = "login")
	  public void verifyValidLogin() throws InterruptedException
	  {
		  lp.clickOnSignIn();
		  lp.verifyValidLogin();
		  String logUser=lp.getLoggedUserName();
		 
		  Assert.assertEquals(logUser,"demouser", "Login Failed! username not displayed.");
	  }
	  
	  @Test(priority=2)
	  public void verifyInvalidLogin() throws InterruptedException
	  {
		  lp.clickOnSignIn();
		  lp.verifyInvalidLogin();
		  
		  AssertJUnit.assertTrue(lp.getErrorMsg().contains("Invalid"));
		  
	  }
	  
	  @Test(priority=3)
	  public void verifyEmptyLogin()
	  {
		  lp.clickOnSignIn();
		  lp.clickOnLogin();
		  AssertJUnit.assertTrue(lp.getErrorMsg().contains("Invalid"));
		  
	  }
	  
	  
}
