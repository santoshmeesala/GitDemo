import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WindowHandleAssignment {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://the-internet.herokuapp.com/");
		driver.findElement(By.linkText("Multiple Windows")).click();
		driver.findElement(By.xpath("(//a[@target='_blank'])[1]")).click();
		Set<String> window = driver.getWindowHandles();
		 Iterator<String>it = window.iterator();
		String parentId = it.next();
		String childId = it.next();
		driver.switchTo().window(childId);
		System.out.println(driver.findElement(By.className("example")).getText()); // By.xpath("//div/h3");
		driver.switchTo().window(parentId);
		System.out.println(driver.findElement(By.cssSelector("div h3")).getText()); // By.xpath("//div[@id='content']/div/h3")
		
		
}

}
