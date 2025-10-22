package autprac.selprac;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import autprac.Abstractcomponent.Abstract;
public class ProductCatalogue extends Abstract 
{
 WebDriver driver;
 public  ProductCatalogue(WebDriver driver)

 {
	    super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
 }
 @FindBy(css=".mb-3")
 List<WebElement> products;
 @FindBy(css="[routerlink*='cart']")
 WebElement cart;
 By productsBy = By.cssSelector(".mb-3");
 By addtocart=By.cssSelector(".card-body button:last-of-type");
By toastmsg= By.cssSelector("#toast-container");
@FindBy(css=".ng-animating")
WebElement anim;
 public List<WebElement> getProductList()
 {
		waitForElementToAppear(productsBy);
		return products;
 }
public WebElement getProductByName(String productName)
 {
	 WebElement prod =	products.stream().filter(product->
		product.findElement(By.cssSelector("b")).getText().equals(productName)).findFirst().orElse(null);
		prod.findElement(By.cssSelector(".card-body button:last-of-type")).click();
		return prod;
 }
public void addToCart(String productName)
{
	WebElement prod=getProductByName(productName);
	prod.findElement(addtocart).click();
	waitForElementToAppear(toastmsg);
	waitForElementToDisappear(anim);
	
	
	//driver.findElement(By.cssSelector("[routerlink*='cart']")).click();
	
}


{
	
}
}



 
