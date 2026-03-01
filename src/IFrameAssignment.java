import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.By;

public class IFrameAssignment {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://the-internet.herokuapp.com/");
		driver.findElement(By.linkText("Nested Frames")).click();
		//driver.switchTo().frame("frame-top");
		//driver.switchTo().frame("frame-middle"); // directly we can pass Id,Name, Index.
		driver.switchTo().frame("frame-top").switchTo().frame("frame-middle"); // we can write like this also.



		//driver.switchTo().frame("frame-middle");



		System.out.println(driver.findElement(By.id("content")).getText());


		
		

	}

}
