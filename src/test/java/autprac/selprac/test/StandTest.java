package autprac.selprac.test;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import autprac.selprac.LandingPage;
import autprac.selprac.ProductCatalogue;
import data.DataReader;
import io.github.bonigarcia.wdm.WebDriverManager;
public class StandTest
{
	@Test(dataProvider="getData",groups= {"Purchase order"})
	public void submitOrder(HashMap<String,String>input)
	{
		WebDriverManager.chromedriver().setup();
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		String prodname= "ZARA COAT 3";
		driver.get("https://rahulshettyacademy.com/client");
		LandingPage landingpage=new LandingPage(driver);
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
		landingpage.login(input.get("email"),input.get("password"));
		ProductCatalogue productcatalog=new ProductCatalogue(driver);
		productcatalog.getProductList();
		productcatalog.addToCart(prodname);
		driver.findElement(By.cssSelector("[routerlink*='cart']")).click();
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(5));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".cartSection")));
		productcatalog.goToCart();
		List <WebElement> cartProducts = driver.findElements(By.cssSelector(".cartSection h3"));		
		Boolean match = 	cartProducts.stream().anyMatch(cartProduct-> cartProduct.getText().equalsIgnoreCase(prodname));
		Assert.assertTrue(match);
		driver.findElement(By.cssSelector(".totalRow button")).click();
		Actions a = new Actions(driver);
		a.sendKeys(driver.findElement(By.cssSelector("[placeholder='Select Country']")), "india").build().perform();
		WebDriverWait wait1 = new WebDriverWait(driver,Duration.ofSeconds(5));
		wait1.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".ta-results")));
		
		driver.findElement(By.xpath("(//button[contains(@class,'ta-item')])[2]")).click();
		driver.findElement(By.cssSelector(".action__submit")).click();
		
		String confirmMessage = driver.findElement(By.cssSelector(".hero-primary")).getText();
		Assert.assertTrue(confirmMessage.equalsIgnoreCase("THANKYOU FOR THE ORDER."));
		
		}
	@DataProvider
	public Object[][] getData() throws IOException
	{
//		HashMap<String,String>map=new HashMap<String,String>();
//		map.put("email","khushi21@gmail.com");
//		map.put("pasword","Shivjee21@");
//		HashMap<String,String>map1= new HashMap<String,String>();
//		map1.put("email","khushbu23pandey@gmail.com");
//		map1.put("pasword","Shivangi21@");
		DataReader reader=new DataReader();
		List<HashMap<String,String>>data= reader.getJsonDataToString(System.getProperty("user.dir")+"//src//test//java//data//PurchaseOrder.json");
		return new Object[][] {{data.get(0)},{data.get(1)}};
	}
	
	
	
		
			
	
	}
	

