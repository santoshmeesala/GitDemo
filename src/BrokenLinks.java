import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class BrokenLinks {

	public static void main(String[] args) throws MalformedURLException, IOException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		// Broken URL
		// Step1 - IS to get all urls tied up to the links using selenium.
		// Java methods will call URL's and gets you the status code
		// If status code >400 then that url is not working ---> link which is tied to url is broken
		// 'a[href*="SoapUI"]'
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		String url= driver.findElement(By.cssSelector("a[href*='brokenlink']")).getAttribute("href");
		System.out.println(url);
		HttpURLConnection conn = (HttpURLConnection)new URL(url).openConnection(); // Opens a connection to the server, Returns a generic URLConnection.
		//Type casting is required because:
		//openConnection() returns URLConnection

		//We need HTTP-specific methods like setRequestMethod()

		//This allows us to work with HTTP features
		
		conn.setRequestMethod("HEAD"); // Sets the HTTP request type to HEAD. Fetches only headers, Does not download page content
		conn.connect();  //  Sends the request to the server. Establishes the connection
		int response = conn.getResponseCode(); // Retrieves the HTTP response code sent by the server
		System.out.println(response);
		
		

	}

}
