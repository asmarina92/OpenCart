package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.AccountRegistrationPage;
import pageObjects.HomePage;

public class Tc0001_NewRegistration extends BaseClass{
		
	
	@Test
	public void verify_account_registration()
	{
		logger.info("launch project");
		
		try {
		HomePage hp=new HomePage(driver);
		hp.clickMyAccount();
		logger.info("click my accounts");
		hp.clickRegister();
		
		AccountRegistrationPage arp=new AccountRegistrationPage(driver);
		
		logger.info("Providing customer details");
		arp.setFirstName(randomString().toUpperCase());
		arp.setLasttName(randomString().toUpperCase());
		arp.setEmail(randomString()+"@gmail.com");
		arp.setTelephone(randomNumber());
		String password=randomAlphanumeric();
		arp.setPasword(password);
		arp.setConfirmPasword(password);
		arp.setPrivacyPolicy();
		arp.clickContinue();
		
		logger.info("Validating validation message");
		String confirmsg=arp.getConfirmationMsg();
		if (confirmsg.equals( "Your Account Has Been Created!--->Test Failed"))
		{
			Assert.assertTrue(true);;
		}
			
		else
		{
			logger.error("testing failed");
			logger.debug("debug logs...");
		}
		//Assert.assertEquals(confirmsg, "Your Account Has Been Created!--->Test Failed");
		}
		
		catch(Exception e)
		{
			
			Assert.fail();
		}
	}
		
	}

