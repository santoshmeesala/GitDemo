import java.util.List;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class WebTableSorting {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/seleniumPractise/#/offers");
		// Click on column
		driver.findElement(By.xpath("//tr/th[1]")).click();
		
		// Capture all webElements into list
		List<WebElement> ele = driver.findElements(By.xpath("//tr/td[1]"));
		
		// capture text of all WebElements into new (original) list
		List<String> originalList = ele.stream().map(s->s.getText()).collect(Collectors.toList());
		
		// Sort on the original list of step3--> SortedList
		
		List<String>sortedList = originalList.stream().sorted().collect(Collectors.toList());
		
		// Compare original List vs sorted List.
		Assert.assertTrue(originalList.equals(sortedList));
		List<String> price;
		// Scan the name column with getText--> Beans--> print the price of the Benas.
		do {
			
			List<WebElement> elements = driver.findElements(By.xpath("//tr/td[1]"));
		 price = elements.stream().filter(s->s.getText().contains("Rice")).map(s->getpriceVeggie(s)).collect(Collectors.toList());
		
		price.forEach(a->System.out.println(a));
		if(price.size()<1)
		{
			driver.findElement(By.xpath("//a[@aria-label='Next']")).click();
		}
		}while(price.size()<1);

	}

	private static String getpriceVeggie(WebElement s) {
		String priceValue = s.findElement(By.xpath("following-sibling::td[1]")).getText();
		return priceValue;
	}

}
