package testNG;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class TestNG2 {
	@Test
	public void webLogiCarLoan()
	{
		System.out.println("Weblogin car loan");
	}
	
	@Test (groups= {"Smoke"})
	public void mobileLoginCarLoan()
	{
		System.out.println("Mobile Login car loan");	
	}
    
	@Test (dependsOnMethods= {"webLogiCarLoan"}) // if come across situation like, we need to execute "webLogiCarLoan" method before executing "apiLoginCarLoan" then we follow this.
	public void apiLoginCarLoan()
	{
		System.out.println("API Login car loan");
	}
	
	@Test (enabled=true)
	public void helperAttributes()
	{
		System.out.println("If we know BUG in particular test folder then we no need to generate error reports using testNG then use this helper attribute. it will skip the particular test folder ");
	}
	
	@Test(timeOut=4000)
	public void timeoutHelperAttribute()
	{
		System.out.println("timeout helper attribute we use when particular test takes more than usual time. if we mention as above it will wait until reaches the mentioned time");
	}
	@Test (dataProvider="getData")
	public void dataProvider(String username, String password)
	{
		System.out.println("data send to this method using DataProvider annotation");
		System.out.println(username);
		System.out.println(password);
	}
	@DataProvider
	public Object[][] getData()
	{
		// 1st combination - username password - good credit history = row
		// 2nd - username password - no credit history
		// 3rd - fraudlent credit history
		Object[][] data = new Object[3][2]; // here 3 = rows count and 2= colums(values). Rows = number of test executions

                                            // Columns = parameters passed to the test method
		// 1st data set
		data[0][0]= "firstsetusername";
		data[0][1]= "firstpassword";
		// 2nd data set
		data[1][0]="secondsetusername";
		data[1][1]="secondpassword";
		// 3rd set
		data[2][0]= "thirdsetusername";
		data[2][1]="thirdpassword";
		return data;
		
		
	}
}
