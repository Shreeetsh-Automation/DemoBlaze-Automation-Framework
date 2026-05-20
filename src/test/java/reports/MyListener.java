package reports;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

import utilities.ScreenshotUtils;

public class MyListener implements ITestListener {
	ExtentReports extent=ExtentManager.getReportobjects();
	ExtentTest test;
	
	public void onTestStart(ITestResult result) 
	{
	    test=extent.createTest(result.getName());
	  }
	
	public void onTestSuccess(ITestResult result) 
	{
	    test.pass("Test passed...");
	  }
	
	public void onTestFailure(ITestResult result) 
	{
		test.fail(result.getThrowable());

        try
        {
            Object currentClass =
                    result.getInstance();

            base.BaseTest base =
                    (base.BaseTest) currentClass;

            String imgPath =
                    ScreenshotUtils.CaptureScreenshot(
                            base.driver,
                            result.getName());

            test.addScreenCaptureFromPath(imgPath);

        }

        catch(Exception e)
        {
            e.printStackTrace();
        }
	  }
	
	public void onTestSkipped(ITestResult result) 
	{
	    test.skip("Test Skipped...");
	  }
	
	public void onFinish(ITestContext context) 
	{
	    extent.flush();
	  }


}
