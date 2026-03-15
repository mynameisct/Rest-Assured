package listeners;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import utils.AppLogger;
import utils.ReportManager;
import org.apache.logging.log4j.Logger;

public class TestListener implements ITestListener {
    private static final Logger log = AppLogger.getLogger(TestListener.class);

    @Override
    public void onStart(ITestContext context) {
        log.info("=== Test Suite Started: " + context.getName() + " ===");
    }

    @Override
    public void onFinish(ITestContext context) {
        log.info("=== Test Suite Finished: " + context.getName() + " ===");
        ReportManager.flushReport();
    }

    @Override
    public void onTestStart(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        log.info(">>> Starting Test: " + testName);
        ReportManager.createTest(testName);
        ReportManager.logInfo(log, "Test started: " + testName);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        log.info("✔ Test Passed: " + testName);
        ReportManager.logPass(log, "Test passed: " + testName);
    }

    @Override
    public void onTestFailure(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        log.error("✘ Test Failed: " + testName, result.getThrowable());
        ReportManager.logFail(log, "Test failed: " + testName +
                " | Exception: " + result.getThrowable().getMessage());
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        log.warn("⚠ Test Skipped: " + testName);
        ReportManager.logInfo(log, "Test skipped: " + testName);
    }
}
