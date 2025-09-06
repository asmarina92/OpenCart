package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;


	public class AccountRegistrationPage extends BasePage{
		//constructor call invoke from parents class
		public AccountRegistrationPage(WebDriver driver)
		{
			super(driver);
		}
		
	
		//locators
		@FindBy(xpath="//input[@id='input-firstname']")
		WebElement txtFirstName;
		
		@FindBy(xpath="//input[@id='input-lastname']")
		WebElement txtLasttName;
		
		@FindBy(xpath="//input[@id='input-email']")
		WebElement txtEmail;
		
		@FindBy(xpath="//input[@id='input-telephone']")
		WebElement txtTelephone;
		
		@FindBy(xpath="//input[@id='input-password']")
		WebElement txtPassword;
		
		@FindBy(xpath="//input[@id='input-confirm']")
		WebElement txtConfirmPassword;
		
		@FindBy(xpath="//input[@name='agree']")
		WebElement chkAgree;
		
		@FindBy(xpath="//input[@value='Continue']")
		WebElement btnContinue;
		
		@FindBy(xpath="//h1[normalize-space()='Your Account Has Been Created!']")
		WebElement msgConfirmation;
		
		
		//methods
		
		public void setFirstName(String fname)
		{
			txtFirstName.sendKeys(fname);
			
		}
		
		public void setLasttName(String Lname)
		{
			txtLasttName.sendKeys(Lname);
			
		}
		
		public void setEmail(String email)
		{
			txtEmail.sendKeys(email);
			
		}
		
		public void setTelephone(String telephone)
		{
			txtTelephone.sendKeys(telephone);
			
		}
		
		public void setPasword(String password)
		{
			txtPassword.sendKeys(password);
			
		}
		
		public void setConfirmPasword(String Confirmpassword)
		{
			txtConfirmPassword.sendKeys(Confirmpassword);
			
		}
		
		
		public void setPrivacyPolicy()
		{
			chkAgree.click();
			
		}
		
		public void clickContinue( )
		{
			btnContinue.click();
			
		}
		
		public String getConfirmationMsg() {
			try {
				return (msgConfirmation.getText());
			} catch (Exception e) {
				return (e.getMessage());
			}
		}
		
}

	

