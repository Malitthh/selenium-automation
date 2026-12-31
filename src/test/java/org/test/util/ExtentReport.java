package org.test.util;

import org.test.util.files.ConfigDataProvider;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

/** Creates the HTML report in target/report/index.html. */
final class ExtentReport {

	private static final String REPORT_FILE = "target/report/index.html";

	private ExtentReport() {
	}

	static ExtentReports create() {
		ExtentSparkReporter html = new ExtentSparkReporter(REPORT_FILE);
		html.config().setDocumentTitle("Sauce Demo test report");
		html.config().setReportName("Sauce Demo test report");

		ExtentReports report = new ExtentReports();
		report.attachReporter(html);
		report.setSystemInfo("Browser", ConfigDataProvider.getBrowser());
		report.setSystemInfo("Headless", String.valueOf(ConfigDataProvider.isHeadless()));
		report.setSystemInfo("URL", ConfigDataProvider.getUrl());
		return report;
	}
}
