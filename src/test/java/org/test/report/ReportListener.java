package org.test.report;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import java.util.Arrays;
import java.util.Date;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.test.tests.BaseTest;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

/** Writes target/report/index.html: every test under its risk, and a screenshot when a test failed. */
public final class ReportListener implements ITestListener {

    private static final String FILE = "target/report/index.html";

    private final ExtentReports report = new ExtentReports();

    public ReportListener() {
        ExtentSparkReporter html = new ExtentSparkReporter(FILE);
        html.config().setDocumentTitle("Sauce Demo test report");
        html.config().setReportName("Sauce Demo test report");
        report.attachReporter(html);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        addToReport(result).pass("Passed");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        ExtentTest entry = addToReport(result).fail(result.getThrowable());
        if (((BaseTest) result.getInstance()).driver() instanceof TakesScreenshot browser) {
            String screenshot = browser.getScreenshotAs(OutputType.BASE64);
            entry.addScreenCaptureFromBase64String(screenshot, "The page when the test failed");
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        addToReport(result).skip(result.getThrowable().getMessage());
    }

    @Override
    public void onFinish(ITestContext context) {
        report.flush();
    }

    private ExtentTest addToReport(ITestResult result) {
        String parameters = result.getParameters().length == 0 ? "" : " " + Arrays.toString(result.getParameters());
        ExtentTest entry = report.createTest(
                result.getMethod().getMethodName() + parameters,
                result.getMethod().getDescription());
        entry.assignCategory(result.getMethod().getGroups());
        entry.getModel().setStartTime(new Date(result.getStartMillis()));
        entry.getModel().setEndTime(new Date(result.getEndMillis()));
        return entry;
    }
}
