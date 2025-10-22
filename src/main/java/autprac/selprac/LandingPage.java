package autprac.selprac;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
public class LandingPage 
{
	WebDriver driver;

public LandingPage (WebDriver driver)
{
	this.driver=driver;
	PageFactory.initElements(driver, this);
}
@FindBy(xpath=("//input[@id='userEmail']"))
WebElement useremail;
@FindBy(css="#userPassword")
WebElement userpassword;
@FindBy(css="#login")
WebElement submit;
public void login(String email,String pasword)
{
	useremail.sendKeys(email);
	userpassword.sendKeys(pasword);
	submit.click();
}

public void goTo()
{
	driver.get("http://rahulshettyacademy.com/client");
}

}
