package autoprac.selprac.testcomponents;
import java.io.IOException;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import autoprac.selprac.resources.ExtentReporterNG;
public class Listeners  extends BaseTest implements ITestListener 
{
	ExtentTest test;
	ExtentReports extent= ExtentReporterNG.getReportObject();
   public void onTestStart(ITestResult result)
	{
		test=extent.createTest(result.getMethod().getMethodName());
	}
	public void onTestSuccess(ITestResult result)
	{
		test.log(Status.PASS,"Test Passed");
	}
	public void onTestFailure(ITestResult result)
	{
		
		test.fail(result.getThrowable());
		String filePath = null;
		try {
			filePath= getScreenshot(result.getMethod().getMethodName(),driver);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		test.addScreenCaptureFromPath(filePath,result.getMethod().getMethodName());
		//Screenshot,attach report
	}
	
	public void onFinish(ITestContext context)
	{
		extent.flush();
	}
}
