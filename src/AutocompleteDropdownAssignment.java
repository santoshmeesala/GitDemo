import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AutocompleteDropdownAssignment {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		driver.findElement(By.id("autocomplete")).sendKeys("ind");
		Thread.sleep(2000);
		driver.findElement(By.id("autocomplete")).sendKeys(Keys.DOWN);
		driver.findElement(By.id("autocomplete")).sendKeys(Keys.DOWN);
		System.out.println(driver.findElement(By.id("autocomplete")).getAttribute("value"));
		
		// To extract a value from an input field using JavaScript Executor in Selenium, you use executeScript() and return the DOM element’s value.
		
		// WebElement element = driver.findElement(By.id("autocomplete"));
		//JavascriptExecutor js = (JavascriptExecutor) driver;

		//String value = (String) js.executeScript("return arguments[0].value;", element);
		//System.out.println(value);
		
		// This method is useful when: getAttribute("value") does not work.



		
		
		

	}

}
