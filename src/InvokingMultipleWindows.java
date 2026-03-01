/* THESE ARE ALL SELENIUM4 FEATURES 8*/

// Invoking multiple windows/tabs from selenium using one driver instance.
// Scenario:
// Navigate to : https://rahulshettyacademy.com/angularpractice/
// Fill the "Name" field with first course name available at
// https://rahulshettyacademy.com
// Taking "webElement" partial screenshot with selenium.
// Get Height width of webElement using selenium.
import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.Set;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class InvokingMultipleWindows {

	public static void main(String[] args) throws IOException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/angularpractice/");
		driver.switchTo().newWindow(WindowType.WINDOW); // But controller still in homewindow only.
		Set<String> handles = driver.getWindowHandles();
		Iterator<String>it = handles.iterator();
		String parentWindowId = it.next();
		String childWindowId = it.next();
		driver.switchTo().window(childWindowId);
		driver.get("https://rahulshettyacademy.com/");
		String courseName = driver.findElements(By.cssSelector("h3[class*='font-bold text-lg group-hover']")).get(0).getText();
		driver.switchTo().window(parentWindowId);
		driver.findElement(By.cssSelector("[name='name']")).sendKeys(courseName);
		WebElement name =driver.findElement(By.cssSelector("[name='name']"));
		// ScreenShot
		File file = name.getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(file, new File("logo.png"));
		
		// Get Height and Width.
		
		System.out.println(name.getRect().getDimension().getHeight());
		System.out.println(name.getRect().getDimension().getWidth());
		
	

	}

}
