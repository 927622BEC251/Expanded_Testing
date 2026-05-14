package com.expandtesting.utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import java.nio.file.Files;
import java.nio.file.Path;

public final class ExtentReportManager {
    private static ExtentReports extentReports;

    private ExtentReportManager() {
    }

    public static synchronized ExtentReports getReport() {
        if (extentReports == null) {
            try {
                Files.createDirectories(Path.of("reports"));
            } catch (Exception ignored) {
            }
            ExtentSparkReporter reporter = new ExtentSparkReporter("reports/expandtesting-advanced-report.html");
            reporter.config().setDocumentTitle("ExpandTesting Selenium Evidence");
            reporter.config().setReportName("ExpandTest Advanced Automation Dashboard");
            reporter.config().setTheme(Theme.DARK);
            reporter.config().setTimeStampFormat("yyyy-MM-dd HH:mm:ss");
            reporter.config().setCss("""
                    body { background: #0f172a; }
                    .badge-primary, .badge-success { border-radius: 999px; }
                    .test-content .details { border-radius: 10px; }
                    .card-panel { box-shadow: 0 18px 50px rgba(0,0,0,.28); border-radius: 14px; }
                    .header { background: linear-gradient(120deg,#0f172a,#115e59,#7c2d12); }
                    .brand-logo { font-weight: 800; letter-spacing: .2px; }
                    .status.pass { color: #34d399; }
                    .status.fail { color: #fb7185; }
                    """);
            reporter.config().setJs("""
                    document.addEventListener('DOMContentLoaded', () => {
                      const title = document.querySelector('.brand-logo');
                      if (title) title.textContent = 'ExpandTest Evidence Lab';
                    });
                    """);
            extentReports = new ExtentReports();
            extentReports.attachReporter(reporter);
            extentReports.setSystemInfo("Framework", "Selenium Java POM TestNG");
            extentReports.setSystemInfo("Execution", "Maven testng.xml");
        }
        return extentReports;
    }
}
