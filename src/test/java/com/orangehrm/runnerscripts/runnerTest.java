package com.orangehrm.runnerscripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.Test;
import com.orangehrm.genericscripts.BasePage;
import com.orangehrm.obj_utilities.Object_Utilities;
import com.orangehrm.utilities.ReadExcel;
import com.orangehrm.obj_utilities.*;

public class runnerTest extends BasePage {
	
	
//	@Test(dataProvider = "UserData",dataProviderClass=ReadExcel.class)
//	
//	
//	
//	public void Testcase1(String fn,String mn,String ln)
//	{
//		dp.pimBtn();
//		pp.addEmp();
//		pp.enterfnTf(fn);
//		pp.entermnTf(mn);
//		pp.enterlnTf(ln);
//		pp.saveBtn();
//		System.out.println("Runner");
//		
//	}
//	@Test
//	public void Testcase2() throws InterruptedException
//	{
//		dp.pimBtn();
//		pp.addEmp();
//		pp.enterfnTf("Suraj");
//		Thread.sleep(2000);
//		pp.clearfnTf();
//		
//		pp.entermnTf("Y");
//		pp.clearmnTf();
//		Thread.sleep(2000);
//		pp.enterlnTf("S");
//		pp.clearlnTf();
//		Thread.sleep(2000);
//		System.out.println("Runner");
//		Assert.fail();
//	}
	@Test
	public void Testcase3() throws InterruptedException
	{
		ScrollActions.scrollBottomOfPage(driver);
		Thread.sleep(4000);
		ScrollActions.scrollTopOfPage(driver);
		Thread.sleep(4000);
	}
//	@Test
//	public void Testcase4() throws InterruptedException
//	{
//		driver.navigate().to("https://demoapps.qspiders.com/ui/dropdown/multiSelect?sublist=1");
//		Thread.sleep(4000);
//		//Select options
//		WebElement drpdwn = driver.findElement(By.id("select-multiple-native"));
//		DropDown.selectDropDown(drpdwn,1);
//		Thread.sleep(2000);
//		DropDown.selectDropDown(drpdwn,"Mens Cotton Jacket");
//		Thread.sleep(2000);
//		DropDown.selectDropDown(drpdwn,"Fjallraven - Foldsac...");
//		Thread.sleep(2000);
//		//get Options
//		DropDown.readOptions(drpdwn,"getallselected");
//		DropDown.readOptions(drpdwn,"getfirstselected");
//		DropDown.readOptions(drpdwn,"getoptions");
//		//Deselect Options
//		DropDown.deSelect(drpdwn,"Mens Cotton Jacket");
//		Thread.sleep(2000);
//		DropDown.deSelect(drpdwn,1);
//		Thread.sleep(2000);
//		DropDown.deSelect(drpdwn,"Fjallraven - Foldsac...");
//		
//		driver.quit();
//	}
	

}
