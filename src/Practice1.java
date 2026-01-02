import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Practice1 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		System.setProperty("Webdriver.chrome.driver", "C:/Users/Dell/Downloads/chromedriver-win64/chromedriver-win64/chromedriver.exe");
		 WebDriver driver = new ChromeDriver();
		 
		 driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		 //count the links present in that page
		 System.out.println(driver.findElements(By.tagName("a")).size());
		 
		 //count the links present in only footer section
		 WebElement footerdriver = driver.findElement(By.id("gf-BIG"));//limiting webdriver scope
		 System.out.println(footerdriver.findElements(By.tagName("a")).size());
		 
		 //count the links in first column of footer section
		 WebElement columndriver = footerdriver.findElement(By.xpath("//tbody/tr/td/ul[1]"));
		 System.out.println(columndriver.findElements(By.tagName("a")).size());
		 
		 //click on each link in the first column in footer section
		 for(int i=1; i<columndriver.findElements(By.tagName("a")).size(); i++)
		 {
			String clickonlinkTab = Keys.chord(Keys.CONTROL, Keys.ENTER);
			columndriver.findElements(By.tagName("a")).get(i).sendKeys(clickonlinkTab);
			 
			 //columndriver.findElements(By.tagName("a")).get(i).click();
			Thread.sleep(5000L);
		 }//opens all the labs
			//now get the title of the links
			Set<String> abc = driver.getWindowHandles();
			Iterator<String> it =abc.iterator();
			
			while(it.hasNext())
			{
				driver.switchTo().window(it.next());
				System.out.println(driver.getTitle());
			}
			
	}

}
