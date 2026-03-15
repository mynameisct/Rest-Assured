package utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import org.apache.logging.log4j.Logger;

import java.io.IOException;

public class ReportManager {
    private static ExtentReports extent;
    private static ThreadLocal<ExtentTest> test = new ThreadLocal<>();

    public static void initReport() throws IOException {
        ExtentSparkReporter reporter = new ExtentSparkReporter("reports/API_Report.html");
        reporter.loadXMLConfig("src/test/resources/extent-config.xml");
        extent = new ExtentReports();
        extent.attachReporter(reporter);
    }

    public static ExtentTest createTest(String testName) {
        ExtentTest extentTest = extent.createTest(testName);
        test.set(extentTest);
        return extentTest;
    }

    public static void logInfo(Logger log, String message) {
        log.info(message);
        test.get().info(message);   // push log into ExtentReports
    }

    public static void logPass(Logger log, String message) {
        log.info("PASS: " + message);
        test.get().pass(message);
    }

    public static void logFail(Logger log, String message) {
        log.error("FAIL: " + message);
        test.get().fail(message);
    }

    public static void flushReport() {
        extent.flush();
    }
}
