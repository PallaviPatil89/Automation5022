package com.TestCases;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import java.io.File;
import java.io.FileInputStream;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.Assert;
import org.testng.annotations.*;

import com.aventstack.extentreports.*;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class OHRMLogin_DDF {

    WebDriver driver;
    ExtentReports extent;
    ExtentTest test;

    // ---------- Path Setup ----------
    String excelPath = "ExcelFiles\\\\LoginData_OHRM.xlsx";
    String reportPath = "Reports/LoginReport.html";
    String screenshotDir = "Screenshots/";

    // ---------- Excel Data Reader ----------
    public Object[][] readExcelData(String filePath, String sheetName) throws Exception {
        FileInputStream fis = new FileInputStream(filePath);
        Workbook wb = new XSSFWorkbook(fis);
        Sheet sheet = wb.getSheet(sheetName);
        int rowCount = sheet.getPhysicalNumberOfRows();
        int colCount = sheet.getRow(0).getLastCellNum();

        Object[][] data = new Object[rowCount - 1][colCount];
        for (int i = 1; i < rowCount; i++) {
            for (int j = 0; j < colCount; j++) {
                data[i - 1][j] = sheet.getRow(i).getCell(j).toString();
            }
        }
        wb.close();
        return data;
    }

    // ---------- Extent Report Setup ----------
    @BeforeSuite
  public void setupReport() {
        ExtentSparkReporter reporter = new ExtentSparkReporter(reportPath);
        extent = new ExtentReports();
        extent.attachReporter(reporter);
    }

    // ---------- Launch Browser ----------
    @BeforeTest
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
    }

    // ---------- Data Provider ----------
    @DataProvider(name = "LoginData")
    public Object[][] getData() throws Exception {
        return readExcelData(excelPath, "Sheet1");
    }

    // ---------- Capture Screenshot ----------
    public String takeScreenshot(String testName) throws Exception {
        File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        String timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        String dest = screenshotDir + testName + "_" + timeStamp + ".png";
        FileHandler.copy(src, new File(dest));
        return dest;
    }

    // ---------- Test Case ----------
    @Test(dataProvider = "LoginData")
    public void loginTest(String username, String password) throws Exception {
     test = extent.createTest("Login Test: " + username + " / " + password);

        // Wait for login page to load
        Thread.sleep(2000);

        // ---------- Perform Login ----------
        driver.findElement(By.name("username")).clear();
        driver.findElement(By.name("username")).sendKeys(username);

        driver.findElement(By.name("password")).clear();
        driver.findElement(By.name("password")).sendKeys(password);
        
        String screenshotPath = takeScreenshot(username);

        driver.findElement(By.xpath("//button[@type='submit']")).click();

        Thread.sleep(3000);

        // ---------- Validation ----------
        boolean loginSuccess;
        try {
            WebElement profile = driver.findElement(By.xpath("//p[@class='oxd-userdropdown-name']"));
            loginSuccess = profile.isDisplayed();
        } catch (Exception e) {
            loginSuccess = false;
        }

        if (username.equalsIgnoreCase("Admin") && password.equals("admin123")) {
            // Valid credentials
            Assert.assertTrue(loginSuccess, "Expected login to succeed for valid credentials");
           test.pass("Valid credentials passed").addScreenCaptureFromPath(screenshotPath);
            
             screenshotPath = takeScreenshot(username);

            // Logout if login is successful
            driver.findElement(By.xpath("//p[@class='oxd-userdropdown-name']")).click();
            Thread.sleep(1000);
            driver.findElement(By.xpath("//a[text()='Logout']")).click();
        } else {
            // Invalid credentials
            Assert.assertFalse(loginSuccess, "Expected login to fail for invalid credentials");
           test.fail("Invalid credentials should fail login").addScreenCaptureFromPath(screenshotPath);
        }
    }

    // ---------- Close Browser ----------
    
  //  @AfterMethod
	@AfterTest
    public void tearDown() {
        driver.quit();
    }

    // ---------- Flush Report ----------
    @AfterSuite
    public void generateReport() {
      extent.flush();
    }
}

