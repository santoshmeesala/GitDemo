package testNG;

import org.testng.Assert;
import org.testng.annotations.Test;

public class TestNG3 {
	@Test
	public void webLoginHomeLoan()
	{
		// Selenium
		System.out.println("Weblogin Home loan");
	}
	
	@Test (groups= {"Smoke"})
	public void mobileLoginHomeLoan()
	{ 
		// appium
		System.out.println("Mobile Login Home loan");	
	}
	
	@Test
	public void santoshSigninHomeLoan()
	{ 
		// appium
		System.out.println("santosh Signin Home loan");	
	}
    
	@Test
	public void santoshLogOutHomeLoan()
	{ 
		// appium
		System.out.println("Santosh LoginOut Home loan");	
	}
    
    
	@Test
	public void apiLoginHomeLoan()
	{
		// RestAPI
		System.out.println("API Login Home loan");
		Assert.assertTrue(false);
	}
}
