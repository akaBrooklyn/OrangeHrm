package com.orangehrm.reports;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class ExtentManager {
    private static ExtentReports extent;

    public synchronized static ExtentReports getExtentReports() {
        if (extent == null) {
            try {
                Path out = Paths.get("test-output");
                Files.createDirectories(out);
                String reportPath = out.resolve("ExtentReport.html").toAbsolutePath().toString();
                ExtentSparkReporter spark = new ExtentSparkReporter(reportPath);
                spark.config().setReportName("OrangeHRM Automation Report");
                extent = new ExtentReports();
                extent.attachReporter(spark);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return extent;
    }
}
