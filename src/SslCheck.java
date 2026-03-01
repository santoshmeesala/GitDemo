import java.lang.reflect.Proxy;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.safari.SafariOptions;

public class SslCheck {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ChromeOptions option  = new ChromeOptions(); // is used when you want Chrome to ignore SSL certificate errors.
		
		option.setAcceptInsecureCerts(true);
		SafariOptions option1 = new SafariOptions();
		option1.setAcceptInsecureCerts(true);
		FirefoxOptions option3 = new FirefoxOptions();
		option3.setAcceptInsecureCerts(true);
          WebDriver driver = new ChromeDriver(option);
          driver.get("https://expired.badssl.com/");
         System.out.println(driver.getTitle());
      driver.close();
         EdgeOptions option2 = new EdgeOptions();
 		option2.setAcceptInsecureCerts(true);
         WebDriver driver1 = new EdgeDriver(option2);
         driver1.get("https://expired.badssl.com/");
         System.out.println(driver1.getTitle());
         driver1.close();
	}

}

// This code related to ChromeCapabilities visit this website : https://developer.chrome.com/docs/chromedriver/capabilities
// This can we use Blocking the popups, Add proxy, set download directory.
