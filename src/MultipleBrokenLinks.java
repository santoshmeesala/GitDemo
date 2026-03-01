// Program of find the Broken lInk in multiple Links using SoftAssertions.

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;

public class MultipleBrokenLinks {

	public static void main(String[] args) throws MalformedURLException, IOException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		List<WebElement>links =driver.findElements(By.cssSelector("li[class='gf-li'] a"));
		SoftAssert a = new SoftAssert(); // Soft assertions do not stop test execution
		
		// Failures are stored internally

		// assertAll() throws the failure at the end


		for(WebElement link:links)
		{
			String url = link.getAttribute("href");
			 HttpURLConnection conn = (HttpURLConnection)new URL(url).openConnection();
			 conn.setRequestMethod("HEAD");
			 conn.connect();
			int response= conn.getResponseCode();
			System.out.println(response);
			a.assertTrue(response<400, "The link with text" + link.getText()+ "is broken with code" + response);
			
			/*if(response>400)
			{
				System.out.println("The link with text" + link.getText()+ "is broken with code" + response);
				Assert.assertTrue(false);
			}*/
		}
		
		a.assertAll(); // assertAll() collects and reports all soft assertion failures that occurred in the test.
		
		//If you do not call assertAll(), the test will PASS even if assertions failed.
		

	}

}
