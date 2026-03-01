package testNG;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeSuite;

public class TestNG1 {
	@Test (groups= {"Smoke"})
	public void test()
	{
		System.out.println("TestNG class 2");
	}
	
	@BeforeTest
	public void beforeExecution()
	{
		System.out.println("I will execute First , before execute all test cases with in the test folder");
	}
	
	@BeforeSuite
	public void beforeSuite()
	{
		System.out.println(" i am the no1");
	}
	
	@AfterClass
	public void afterClass()
	{
		System.out.println("After Executing all the methods in the class");
	}
	
	@Parameters({"URL"})
	@Test
	public void parametersMethod(String url)
	{
		System.out.println("personal loan method");
		System.out.println(url);
		
	}

}
