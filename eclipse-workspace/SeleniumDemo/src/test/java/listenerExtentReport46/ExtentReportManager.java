package listenerExtentReport46;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentReportManager implements ITestListener {
	public ExtentSparkReporter sparkReporter; // UI of report
	public ExtentReports extent; // populate commmon info on the report
	public ExtentTest test;// create test case entries in the report & update status of the test methods

	public void onStart(ITestContext context) {

		sparkReporter = new ExtentSparkReporter(System.getProperty("user.dir") + "/reports/myReport.html");
		sparkReporter.config().setDocumentTitle("Automation Report");// title of report
		sparkReporter.config().setReportName("Functional Testing");// name of report
		sparkReporter.config().setTheme(Theme.STANDARD);

		extent = new ExtentReports();
		extent.attachReporter(sparkReporter);

		extent.setSystemInfo("computer name", "Localhost");
		extent.setSystemInfo("browser name ", "chrome");
		extent.setSystemInfo("tester name", "Rohit");
		extent.setSystemInfo("environment", "QA");
		extent.setSystemInfo("os ", "MacM1");

	}

	public void onTestSuccess(ITestResult result) {

		test = extent.createTest(result.getName());// create a new entry in the report
		test.log(Status.PASS, "Test case passed is :" + result.getName());// update status
	}

	public void onTestFailure(ITestResult result) {
		test = extent.createTest(result.getName());
		test.log(Status.FAIL, "Test case Failed is :" + result.getName());
		test.log(Status.FAIL, "Test case cause Failed is :" + result.getThrowable());

	}

	public void onTestSkipped(ITestResult result) {
		test = extent.createTest(result.getName());
		test.log(Status.SKIP, "Test case skipped is :" + result.getName());

	}

	public void onFinish(ITestContext context) {

		extent.flush();

	}

}
