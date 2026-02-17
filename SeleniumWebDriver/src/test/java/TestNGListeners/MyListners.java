package TestNGListeners;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

//Listeners class
public class MyListners implements ITestListener
{
   //Before starting all the test methods
	  public void onStart(ITestContext context) {
		    System.out.println("Test execution started...");
		  }
	  
	//Before starting Test method execution - OnTestStart
	  public void onTestStart(ITestResult result) {
		    System.out.println("Test started...");
		  }
	  
	  
	  //this method will trigger whenever my test method is got passed.
	  public void onTestSuccess(ITestResult result) {
		    System.out.println("Test passed...");
		  }
	  
	//this method will trigger whenever my test method is got failed.
	  public void onTestFailure(ITestResult result) {
		  System.out.println("Test failed...");
		  }
	  
	//this method will trigger whenever my test method is got skipped.
	  public void onTestSkipped(ITestResult result) {
		  System.out.println("Test skipped..");
		  }
	
	  //whenever all my tests are got finished, then I can execute this method.
	  public void onFinish(ITestContext context) {
		  System.out.println("Test execution is completed...");
		  }
}
