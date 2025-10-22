package autprac.selprac;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import autprac.Abstractcomponent.Abstract;
public class CartPage extends Abstract
{
	WebDriver driver;
	public CartPage (WebDriver driver)
	{
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	

}
