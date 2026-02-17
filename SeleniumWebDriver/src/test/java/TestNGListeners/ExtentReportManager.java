package TestNGListeners;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

//This is a Listener class
public class ExtentReportManager implements ITestListener
{
	//These are class variables , we can refer them in multiple methods.
	public ExtentSparkReporter sparkReporter;  //UI of the report
	public ExtentReports extent; //populate common info on the report
	public ExtentTest test; //creating test case entries in the report and update status of the test methods.
	
	public void onStart(ITestContext context)
	{
		sparkReporter = new ExtentSparkReporter(System.getProperty("user.dir") +"/Reports/myReport.html");
		
		sparkReporter.config().setDocumentTitle("Automation Report"); //Title of the report
		sparkReporter.config().setReportName("Functional Testing"); //Name of the report
//		sparkReporter.config().setTheme(Theme.DARK); // Report theme- dark
		sparkReporter.config().setTheme(Theme.STANDARD); // Report theme- light
		
		extent= new ExtentReports();
		extent.attachReporter(sparkReporter);
		
		extent.setSystemInfo("Computer name", "local host");
		extent.setSystemInfo("Environment", "QA");
		extent.setSystemInfo("Tester name", "Pavan");
		extent.setSystemInfo("OS", "windows 10");
		extent.setSystemInfo("Browser name", "Chrome");		
	}
	
	public void onTestSuccess(ITestResult result)
	{
		test=extent.createTest(result.getName()); //create new entry in the report
		test.log(Status.PASS, "Test case Passed is : "+ result.getName());  //update status pass/fail/skip	
	}
	
	public void onTestFailure(ITestResult result)
	{
		test=extent.createTest(result.getName()); //create a new entry in the report
		test.log(Status.FAIL, "Test case Failed is : "+result.getName());  //update status in the report
		test.log(Status.FAIL, "Test case Failed cause is : " + result.getThrowable());  //display error messages in report	
	}
	
	public void onTestSkipped(ITestResult result)
	{
		test=extent.createTest(result.getName()); //create a new entry in the report
		test.log(Status.SKIP, "Test case Skipped is : "+ result.getName()); //update status in the report
	}
	
	public void onFinish(ITestContext context)
	{
		extent.flush();
	}
	
	
	
	
}
