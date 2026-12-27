package api.utilities;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;

public class ExtentReportManager implements ITestListener {

    private static ExtentReports extent;
    private static final ThreadLocal<ExtentTest> test = new ThreadLocal<>();

    /** Lets test classes add their own log lines. */
    public static ExtentTest getTest() {
        return test.get();
    }

    @Override
    public void onStart(ITestContext context) {
        initReport();
    }

    private static synchronized void initReport() {
        if (extent != null) return;   // one report even with several <test> tags

        String time = LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss"));
        ExtentSparkReporter spark =
                new ExtentSparkReporter("reports/API-Report_" + time + ".html");

        spark.config().setDocumentTitle("API Automation Report");
        spark.config().setReportName("API Test Results");
        spark.config().setTheme(Theme.DARK);

        extent = new ExtentReports();
        extent.attachReporter(spark);
        extent.setSystemInfo("Environment", System.getProperty("env", "QA"));
        extent.setSystemInfo("User", System.getProperty("user.name"));
        extent.setSystemInfo("Java", System.getProperty("java.version"));
    }

    @Override
    public void onTestStart(ITestResult result) {
        String name = result.getMethod().getMethodName();
        Object[] params = result.getParameters();
        if (params.length > 0) {
            name += " " + Arrays.toString(params);  // tells DataProvider runs apart
        }
        ExtentTest node = extent.createTest(name);
        node.assignCategory(result.getTestClass().getRealClass().getSimpleName());
        test.set(node);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        test.get().pass("Test passed");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        test.get().fail(result.getThrowable());
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        // a test skipped by a failed config or dependency may never have "started"
        if (test.get() == null
                || !test.get().getModel().getName().startsWith(result.getMethod().getMethodName())) {
            onTestStart(result);
        }
        test.get().skip(result.getThrowable() != null
                ? result.getThrowable().getMessage() : "Test skipped");
    }

    @Override
    public void onFinish(ITestContext context) {
        extent.flush();   // without this, no report is written
    }
}