package com.orangehrm.pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.orangehrm.utilities.PageInitializer;

public class DashboardPageObjects extends PageInitializer {
	@FindBy(className = "oxd-userdropdown-tab")
	private WebElement profileMenu;
	@FindBy(xpath="//a[text()='Logout']")
	private WebElement logoutOption;
	
	@FindBy(xpath="//span[.='PIM']")
	private WebElement pimBtn;
	
	
	public DashboardPageObjects(WebDriver driver) {
		super(driver);
	}
	
	public void profileMenu() {
		profileMenu.click();
	}
	public void logoutOption() {
		logoutOption.click();
	}
	public void pimBtn()
	{
		pimBtn.click();
	}
}
