package com.orangehrm.genericscripts;

import java.io.IOException;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;

import com.orangehrm.pageobjects.DashboardPageObjects;
import com.orangehrm.pageobjects.LoginPageObjects;
import com.orangehrm.pageobjects.PimPageObjects;
import com.orangehrm.utilities.ReadPropertyFile;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BasePage implements I_ApplicationConstants{

	public static WebDriver driver;
	public LoginPageObjects lp;
	public DashboardPageObjects dp;
	public PimPageObjects pp;

	@BeforeClass
	@Parameters("browserName")

	public void initBrowser(String browserName) {
		WebDriverManager.chromedriver().setup();
		WebDriverManager.firefoxdriver().setup();
		switch (browserName.trim().toLowerCase()) {
		case "chrome":
			driver = new ChromeDriver();
			break;
		case "fire":
			driver = new FirefoxDriver();
			break;
		default:
			System.out.println("Invalid Browser");

		}

	}

	@BeforeMethod
	public void launchApplication() throws IOException {
		driver.manage().timeouts().implicitlyWait(waitTimeDuration, TimeUnit.SECONDS);
		driver.manage().window().maximize();
		String url = ReadPropertyFile.readData("testUrl");
		driver.navigate().to(url);
		lp = new LoginPageObjects(driver);
		dp = new DashboardPageObjects(driver);
		pp=new PimPageObjects(driver);
		login();
	}

	public void login() throws IOException {
		String usn = ReadPropertyFile.readData("testUsn");
		lp.enterUsn(usn);
		String psw = ReadPropertyFile.readData("testPsw");
		lp.enterPsw(psw);
		lp.clickLoginBtn();
	}

	@AfterMethod
	public void logout() {
		dp.profileMenu();
		dp.logoutOption();
	}

	@AfterClass
	public void closeBrowser() {
		driver.quit();
	}
}
