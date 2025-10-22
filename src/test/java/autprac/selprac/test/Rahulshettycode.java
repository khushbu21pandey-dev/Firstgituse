package autprac.selprac.test;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;
public class Rahulshettycode {
	@Test
public  void RahulShetty() 
{
			// TODO Auto-generated method stub

			String productName = "ZARA COAT 3";
			WebDriverManager.chromedriver().setup();
			WebDriver driver = new ChromeDriver();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			driver.manage().window().maximize();
			driver.get("https://rahulshettyacademy.com/client");
			driver.findElement(By.id("userEmail")).sendKeys("khushbu23pandey@gmail.com");
			driver.findElement(By.id("userPassword")).sendKeys("Shivangi21@");
			driver.findElement(By.id("login")).click();
			WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(5));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".mb-3")));
				List<WebElement> products = driver.findElements(By.cssSelector(".mb-3"));
			
		WebElement prod =	products.stream().filter(product->
			product.findElement(By.cssSelector("b")).getText().equals(productName)).findFirst().orElse(null);
			prod.findElement(By.cssSelector(".card-body button:last-of-type")).click();
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#toast-container")));
			//ng-animating
			wait.until(ExpectedConditions.invisibilityOf(driver.findElement(By.cssSelector(".ng-animating"))));
			driver.findElement(By.cssSelector("[routerlink*='cart']")).click();
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".cartSection")));


			// Verify product is in cart
			List<WebElement> cartProducts = driver.findElements(By.cssSelector(".cartSection h3"));
			boolean match = cartProducts.stream()
			        .anyMatch(cartProduct -> cartProduct.getText().equalsIgnoreCase(productName));
			Assert.assertTrue(match, "Product not found in cart: " + productName);

			// Click on checkout button
			wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector(".totalRow button"))).click();

			// Enter country using sendKeys (simpler and more reliable)
			WebElement countryInput = driver.findElement(By.cssSelector("[placeholder='Select Country']"));
			countryInput.sendKeys("india");

			// Wait for auto-suggest list to appear
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".ta-results")));

			// Select "India" from the dropdown (safely, by text instead of fixed index)
			List<WebElement> options = driver.findElements(By.cssSelector(".ta-item"));
			for (WebElement option : options) {
			    if (option.getText().equalsIgnoreCase("India")) {
			        option.click();
			        break;
			    }
			}

			// Click on "Place Order" button
			wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector(".action__submit"))).click();

			// Verify order confirmation message
			String confirmMessage = driver.findElement(By.cssSelector(".hero-primary")).getText();
			Assert.assertTrue(confirmMessage.equalsIgnoreCase("THANKYOU FOR THE ORDER."),
			        "Unexpected confirmation message: " + confirmMessage);

		


	}

}
