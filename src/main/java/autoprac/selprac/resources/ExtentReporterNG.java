package autoprac.selprac.resources;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReporterNG 
{
 public static ExtentReports  getReportObject()
 {
	    String path= System.getProperty("user.dir")+"\\reports\\index.html";
		ExtentSparkReporter reporter= new ExtentSparkReporter(path);
		 reporter.config().setReportName("Lululemon Report");
		 reporter.config().setDocumentTitle("Tests Results");
		 
		ExtentReports extent= new  ExtentReports();
		 extent.attachReporter(reporter);
		 extent.setSystemInfo("Tester", "Khushbu Pandey");
		extent.createTest(path);
		return extent;
 }
}
