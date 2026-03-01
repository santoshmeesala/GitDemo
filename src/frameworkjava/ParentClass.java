package frameworkjava;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;
public class ParentClass {
	
	public void doThis()
	{
		System.out.println("i will run");
	}
	
	@BeforeMethod
	public void beforeRun()
	{
		System.out.println("Run me first");
	}
	
	@AfterMethod
	public void afterRun()
	{
		System.out.println("Run me last");
		
	}
	

}
