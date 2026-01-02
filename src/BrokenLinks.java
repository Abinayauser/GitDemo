import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;

public class BrokenLinks {

	public static void main(String[] args) throws MalformedURLException, IOException {
		// TODO Auto-generated method stub
		System.setProperty("Webdriver.chrome.driver", "C:/Users/Dell/Downloads/chromedriver-win64/chromedriver-win64/chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		
		//all the links
		List <WebElement> links=driver.findElements(By.cssSelector("li[class='gf-li'] a"));
		//SoftAssertion
		SoftAssert a =new SoftAssert();
		
		for(WebElement link:links)
		{
			String url=link.getAttribute("href");
			
			HttpURLConnection conn = (HttpURLConnection)new URL(url).openConnection();
		    conn.setRequestMethod("HEAD");
		    conn.connect();
		    int respcode= conn.getResponseCode();
		    System.out.println(respcode);
			
		    //Soft Assertion
		    a.assertTrue(respcode<400, "The link with Text"+link.getText()+" is broken with code" +respcode);
		    /*if(respcode>400)
		    {
		    	System.out.println("The link with Text"+link.getText()+" is broken with code" +respcode);
		    	Assert.assertTrue(false);
		    }*/
		}
		a.assertAll();
		
		
		//broken URL
		//Step 1: to get all the urls tied up to the links using selenium
		//2:Java method will call URLs and gets you the status code
		//3: if status code > 400 then that URL is not working -link which tied to url is broken
	 /*   String url = driver.findElement(By.cssSelector("a[href*='brokenlink']")).getAttribute("href");
	    
	    //step 2
	    HttpURLConnection conn = (HttpURLConnection)new URL(url).openConnection();
	    conn.setRequestMethod("HEAD");
	    conn.connect();
	    int respcode= conn.getResponseCode();
	    System.out.println(respcode);  */
	    
	    
		
	}

}
