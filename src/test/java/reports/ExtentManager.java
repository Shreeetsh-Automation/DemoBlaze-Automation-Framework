package reports;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager {
	
	static ExtentReports extent;
	public static ExtentReports getReportobjects()
	{
		String path=System.getProperty("user.dir")+ "/reports/Extentreport_"+System.currentTimeMillis()+".html";
		ExtentSparkReporter reporter=new ExtentSparkReporter(path);
		reporter.config().setReportName("Automation Results");
		reporter.config().setDocumentTitle("DemoBlaze Report");
		extent=new ExtentReports();
		extent.attachReporter(reporter);
		extent.setSystemInfo("Tester", "Shreetesh");
		return extent;
		
		
	}

}
