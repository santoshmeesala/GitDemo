import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.openqa.selenium.By;

public class Section11Assignment {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		driver.findElement(By.id("checkBoxOption2")).click(); // (By.xpath("//div[@id='checkbox-example']/fieldset/label[2]/input")).click();
		System.out.println(driver.findElement(By.xpath("//label[@for='benz']")).getText()); // (By.xpath("//div[@id='checkbox-example']/fieldset/label[2]"))
		String ele = driver.findElement(By.xpath("//label[@for='benz']")).getText();
       WebElement dropDown = driver.findElement(By.id("dropdown-class-example"));
       Select option = new Select(dropDown);
       option.selectByVisibleText(ele);
       driver.findElement(By.id("name")).sendKeys(ele);
       driver.findElement(By.id("alertbtn")).click();
       String santosh = driver.switchTo().alert().getText();
       if(santosh.contains(ele))
       {
    	  System.out.println("Test is passed");
    	   Assert.assertTrue(true);
       }
       else {
    	   System.out.println("Test is failed");
    	   Assert.assertTrue(false);
       }
       
       driver.switchTo().alert().accept();
       
	}
	

}
