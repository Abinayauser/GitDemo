import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class windowHandles {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.setProperty("Webdriver.chrome.driver", "C:/Users/Dell/Downloads/chromedriver-win64/chromedriver-win64/chromedriver.exe");
		 WebDriver driver = new ChromeDriver();
		 driver.get("https://rahulshettyacademy.com/loginpagePractise/");
		 driver.findElement(By.cssSelector(".blinkingText")).click();
		 
		 //get the IDs of the windows
		 Set <String> window = driver.getWindowHandles(); //[parentid,childid]
		 Iterator <String> it = window.iterator();
		 String parentid = it.next();
		 String childId=it.next();
		 driver.switchTo().window(childId);
		 System.out.println(driver.findElement(By.cssSelector(".im-para.red")).getText());
		 String emailId= driver.findElement(By.cssSelector(".im-para.red")).getText().split("at")[1].trim().split(" ")[0];
		 //switch to parent window
		 driver.switchTo().window(parentid);
		 driver.findElement(By.id("username")).sendKeys(emailId);
		 }

}
