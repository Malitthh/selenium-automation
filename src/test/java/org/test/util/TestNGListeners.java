package org.test.util;

import java.util.Arrays;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.test.util.files.BrowserFactory;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

/** Puts every test in the HTML report, with a screenshot when it fails. */
public class TestNGListeners implements ITestListener {

	private final ExtentReports report = ExtentReport.create();

	@Override
	public void onTestSuccess(ITestResult result) {
		addToReport(result).pass("Passed");
	}

	@Override
	public void onTestFailure(ITestResult result) {
		ExtentTest entry = addToReport(result);
		entry.fail(result.getThrowable());
		WebDriver driver = BrowserFactory.getDriver();
		if (driver != null) {
			String screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BASE64);
			entry.addScreenCaptureFromBase64String(screenshot, "The page when the test failed");
		}
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		ExtentTest entry = addToReport(result);
		if (result.getThrowable() == null) {
			entry.skip("Skipped");
		} else {
			entry.skip(result.getThrowable());
		}
	}

	@Override
	public void onFinish(ITestContext context) {
		report.flush();
	}

	private ExtentTest addToReport(ITestResult result) {
		String name = result.getMethod().getMethodName();
		if (result.getParameters().length > 0) {
			name += " " + Arrays.toString(result.getParameters());
		}
		ExtentTest entry = report.createTest(name, result.getMethod().getDescription());
		entry.assignCategory(result.getTestClass().getRealClass().getSimpleName());
		entry.getModel().setStartTime(new Date(result.getStartMillis()));
		entry.getModel().setEndTime(new Date(result.getEndMillis()));
		return entry;
	}
}
