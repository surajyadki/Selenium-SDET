package com.orangehrm.pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.orangehrm.utilities.PageInitializer;

public class PimPageObjects extends PageInitializer{
	// declaration
	@FindBy(xpath = "//a[.='Add Employee']")
	private WebElement addEmp;
	@FindBy(name = "firstName")
	private WebElement fnTf;
	@FindBy(name = "middleName")
	private WebElement mnTf;
	@FindBy(name = "lastName")
	private WebElement lnTf;
	@FindBy(xpath = "//button[@type='submit']")
	private WebElement saveBtn;

	// initialization
	public PimPageObjects(WebDriver driver) {
		super(driver);
	}

	// utilization

	public void addEmp() {
		addEmp.click();
	}

	public void enterfnTf(String fn) {
		fnTf.sendKeys(fn);
	}
	public void clearfnTf(){
		fnTf.clear();
	}

	public void entermnTf(String mn) {
		mnTf.sendKeys(mn);
	}
	public void clearmnTf(){
		mnTf.clear();
	}

	public void enterlnTf(String ln) {
		lnTf.sendKeys(ln);
	}
	public void clearlnTf(){
		lnTf.clear();
	}
	public void saveBtn() {
		saveBtn.click();
	}

}
