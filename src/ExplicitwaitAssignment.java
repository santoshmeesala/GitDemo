import java.time.Duration;
import java.util.Arrays;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ExplicitwaitAssignment {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
		String[] items = {"iphone X","Samsung Note 8" ,"Nokia Edge","Blackberry"};
		//int j =0;
		driver.get("https://rahulshettyacademy.com/loginpagePractise/");
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(7));
		driver.findElement(By.id("username")).sendKeys("rahulshettyacademy");
		driver.findElement(By.id("password")).sendKeys("learning");
		driver.findElement(By.xpath("//input[@value=\"user\"]")).click();
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("okayBtn")));
		driver.findElement(By.id("okayBtn")).click();
		WebElement dropdown =driver.findElement(By.cssSelector("select.form-control"));
		Select obj = new Select(dropdown);
		obj.selectByVisibleText("Consultant");
		driver.findElement(By.id("terms")).click();
		driver.findElement(By.id("signInBtn")).click();
		wait.until(ExpectedConditions.urlMatches("https://rahulshettyacademy.com/angularpractice/shop"));
		
		//wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("h4 a")));
		List<WebElement> products = driver.findElements(By.xpath("//h4[@class='card-title']"));
		
		for(int i=0;i<products.size();i++)
		{
			String kumar = products.get(i).getText();
			List<String> santosh = Arrays.asList(items);
			System.out.println(kumar);
			if (santosh.contains(kumar))
			{
			
				
				driver.findElements(By.xpath("//button[@class='btn btn-info']")).get(i).click();
				
			Thread.sleep(3000);
			
			}
			
		}
		
	}

}
