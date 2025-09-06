package com.orangehrm.genericscripts;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.orangehrm.utilities.CaptureDefects;
import com.orangehrm.utilities.TimeStamp;

public class EventListeners implements ITestListener,I_ApplicationConstants {
	ExtentSparkReporter reporter;
	ExtentReports report;

	public void onStart(ITestContext context) {
		reporter=new ExtentSparkReporter(ExtentReportPath+context.getName()+"_" + TimeStamp.CurrentTimeStamp() + ".html");
		reporter.config().setDocumentTitle("OrangeHRMSuite1");
		reporter.config().setReportName("RegressionTest");
		report=new ExtentReports();
		report.attachReporter(reporter);
		
		System.out.println("The Suite named "+context.getName()+" execution started");
	}

	public void onFinish(ITestContext context) {
		report.flush();
		System.out.println("The Suite named "+context.getName()+" execution Finished");
	}
	public void onTestStart(ITestResult result) {
		ExtentTest test=report.createTest(result.getName());
		test.log(Status.INFO,result.getName()+" is Started");
		System.out.println("The Test named "+result.getName()+" execution started");
	}
	public void onTestSuccess(ITestResult result) {
		ExtentTest test=report.createTest(result.getName());
		test.log(Status.PASS,result.getName()+" is Sucess");
		System.out.println("The Test named "+result.getName()+" execution Finished");
	}
	public void onTestSkipped(ITestResult result) {
		ExtentTest test=report.createTest(result.getName());
		test.log(Status.SKIP,result.getName()+" is Skipped");
		System.out.println("The Test named "+result.getName()+" execution started");
	}
	public void onTestFailure(ITestResult result) {
		ExtentTest test=report.createTest(result.getName());
		test.log(Status.FAIL,result.getName()+" is Failed");
		System.out.println("The Test named "+result.getName()+" execution Failed");
		try {
			CaptureDefects.getDefect(result.getName());
		}catch (Exception e) {
			// TODO: handle exception
		}
	}
}
