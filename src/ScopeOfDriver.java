import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
public class ScopeOfDriver {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		// Give me the count of links on the page.
		System.out.println(driver.findElements(By.tagName("a")).size());
		WebElement footerDriver = driver.findElement(By.id("gf-BIG")); // Limiting Webdriver Scope.
		// count of footer section links
		System.out.println(footerDriver.findElements(By.tagName("a")).size());
		WebElement columnDriver = footerDriver.findElement(By.xpath("//table/tbody/tr/td[1]/ul"));
		// count of particular column
		System.out.println(columnDriver.findElements(By.tagName("a")).size());

		// Click on each link in the column and check if the pages are opening.
		for(int i=1;i<columnDriver.findElements(By.tagName("a")).size();i++)
		{
			String clickOnLinkTab = Keys.chord(Keys.CONTROL,Keys.ENTER);
			columnDriver.findElements(By.tagName("a")).get(i).sendKeys(clickOnLinkTab);
			Thread.sleep(3000);
		} // it Opens all tabs.
			Set<String>window = driver.getWindowHandles();
			Iterator<String>it = window.iterator(); // Iterator helpful for move from one tab another Tab.
			
			while(it.hasNext()) // it verifies elements/ Window/another window/Window Index presents or not in this iterator.
				{	
				driver.switchTo().window(it.next()); // It moves to next window.
				System.out.println(driver.getTitle());
				
			}
			}

}
