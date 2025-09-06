package pageObjects;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage{
	//constructor call invoke from parents class
	public HomePage(WebDriver driver)
	{
		super(driver);
	}

//list all the locator in the homepage

@FindBy(xpath="//ul[@class='list-inline']//li[@class='dropdown']")
WebElement lnkMyAccount;


@FindBy(xpath="//ul[@class='dropdown-menu dropdown-menu-right']//a[normalize-space()='Register']")
WebElement lnkRegister;


//list of method

public void clickMyAccount()
{
	lnkMyAccount.click();
	
}

public void clickRegister()
{
	lnkRegister.click();
	
}

}

