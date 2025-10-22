package autoprac.selprac.testcomponents;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;
public class BaseTest {
public WebDriver driver;
//	public void initializeDriver() throws IOException
//	{  
//		
//			Properties prop=new Properties();
//			FileInputStream fis=new FileInputStream("C:\\Users\\khush\\eclipse-workspace\\selprac\\src\\main\\java\\autoprac\\selprac\\resources\\Global.properties");
//	             prop.load(fis);
//	            String browsername= prop.getProperty("browser");
//	             if (browsername.equalsIgnoreCase("chrome"))
//	             {
//	            	 
//	            	 WebDriverManager.chromedriver().setup();
//	         	 driver= new ChromeDriver();
//	             }
//	             else 
//	             {
//	            	 System.out.println("browser not found");
//	             }
//	             
//				driver.manage().window().maximize();
//	         	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//	     		
//	}
	public String  getScreenshot(String testCaseName,WebDriver driver) throws IOException
	{
		TakesScreenshot ts=(TakesScreenshot)driver;
		File source= ts.getScreenshotAs(OutputType.FILE);
		File file=new File(System.getProperty("user.dir")+"//reports//"+testCaseName+".png");
        FileUtils.copyFile(source, file);
        return System.getProperty("user.dir")+"//reports//"+testCaseName+".png";
	
		
		 
}
	

}
