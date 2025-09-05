package qspy.crm.OMSB.GenricLibrary;

import java.io.IOException;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class Listners_Class extends Base_Class implements ITestListener{
	SeleniumUtility selutil = new SeleniumUtility();
	ExtentReports report;
	ExtentTest test;
	Javautility jutil = new Javautility();
	
	@Override
	public void onTestStart(ITestResult result) {
		String methodname = result.getName();
		test = report.createTest(methodname);
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		String methodname = result.getName();
		test.log(Status.PASS, methodname+"passes");
	}

	@Override
	public void onTestFailure(ITestResult result) {
	String methodname = result.getName();
	try {
		selutil.takeScreenshot(driver, methodname);
	} catch (IOException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestSkipped(result);
	}

	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestFailedButWithinSuccessPercentage(result);
	}

	@Override
	public void onTestFailedWithTimeout(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestFailedWithTimeout(result);
	}

	@Override
	public void onStart(ITestContext context) {
		String dateAndTime = jutil.dateAndTime();
		ExtentSparkReporter esreport = new ExtentSparkReporter("./ExtentReport/Report"+dateAndTime+".html");
		esreport.config().setDocumentTitle("Report1");
		esreport.config().setReportName("LoginPage Report");
		esreport.config().setTheme(Theme.DARK);
		
		report= new ExtentReports();
		report.attachReporter(esreport);
		report.setSystemInfo("url", "http://localhost:8888");
		report.setSystemInfo("username", "Admin");
		report.setSystemInfo("password", "Ve***93");
		report.setSystemInfo("browser", "Chrome");
		report.setSystemInfo("OS", "Windows");
	}

	@Override
	public void onFinish(ITestContext context) {
		report.flush();
	}
}
