import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;


public class Scrolling {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("window.scrollBy(0,500)");
		Thread.sleep(3000);
		js.executeScript("document.querySelector('.tableFixHead').scrollTop=5000");
		List<WebElement> values =driver.findElements(By.cssSelector(".tableFixHead td:nth-child(4)"));
		
		// td → selects table cell (<td>) elements

        //:nth-child(4) → selects the 4th child of its parent

        // So this selector targets the <td> element that is the 4th child inside its row (<tr>).
		
		int sum =0;
		for (int i=0; i<values.size();i++)
		{
			sum = sum+Integer.parseInt(values.get(i).getText());
			
	}
		System.out.println(sum);
		driver.findElement(By.cssSelector(".totalAmount")).getText();
		int total = Integer.parseInt(driver.findElement(By.cssSelector(".totalAmount")).getText().split(":")[1].trim());
		Assert.assertEquals(sum, total);

}
}

// td:nth-child(4)	Selects the cell that is the 4th child of its parent row
// td:nth-of-type(4)	Selects the 4th <td> in the row ignoring other tag types
// If we move to scroll left then we use this function "document.querySelector('.tableFixHead').scrollLeft=5000"
