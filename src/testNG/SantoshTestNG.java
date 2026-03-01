package testNG;

import org.testng.annotations.Test;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterMethod;

public class SantoshTestNG {
	
	@BeforeClass
	public void beforeClass()
	{
		System.out.println("Before Executing any methods in the class");
	}
	
	@Test (groups= {"Smoke"})
	public void demo()
	{
		System.out.println("TestNG Demo");
	}
	
	@AfterSuite
	public void afterSuite()
	{
		System.out.println("i am the no1 from last");
	}
	@Parameters({"URL","APIKey/Username"})
	@Test
	public void demo2(String urlname, String apikey)
	{
		System.out.println("TestNG Demo2");
		System.out.println(urlname);
		System.out.println(apikey);
	}
	
	@BeforeMethod
	public void beforeMethod()
	{
		System.out.println(" i will execute before every test method in SantoshTestNG class. ");
	}
	
	@AfterMethod
	public void AfterMethod()
	{
		System.out.println(" i will execute after every test method in SantoshTestNG class. ");
	}
	
	
	
	@AfterTest
	public void afterTest()
	{
		System.out.println("i will execute after execute all test cases with in test folder.");
	}
	
	

}
