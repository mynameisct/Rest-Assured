package base;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import utils.ReportManager;

import java.io.IOException;

public class BaseTest {
    @BeforeSuite
    public void setupSuite() throws IOException {
        ReportManager.initReport();
    }

    @AfterSuite
    public void tearDownSuite() {
        ReportManager.flushReport();
    }
}
