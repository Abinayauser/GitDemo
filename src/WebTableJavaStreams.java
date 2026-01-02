import java.util.List;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class WebTableJavaStreams {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.setProperty("Webdriver.chrome.driver", "C:/Users/Dell/Downloads/chromedriver-win64/chromedriver-win64/chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/seleniumPractise/#/offers");
		
		//1.click on the column
		driver.findElement(By.xpath("//tr/th[1]")).click();
		
		//2.capture all the webelements into list
		List<WebElement> elementList=driver.findElements(By.xpath("//tr/td[1]"));
		
		//3. Capture text of all the webelements into new (original) list
		List<String> originalList= elementList.stream().map(s-> s.getText()).collect(Collectors.toList());
		
		//4. sort on the original list of step3 ->sorted list 
		List<String> sortedList=originalList.stream().sorted().collect(Collectors.toList());
		
		//5. compare original list and sorted list
		Assert.assertTrue(originalList.equals(sortedList));
		
		//pagination
		
		List<String> price;
		// scan the name column with getText ->Beans->print the price of the Rice
		do
		{
		List<WebElement> rows = driver.findElements(By.xpath("//tr/td[1]"));
		price = rows.stream().filter(s -> s.getText().contains("Rice"))
		.map(s -> getPriceVeggie(s)).collect(Collectors.toList());
		price.forEach(a -> System.out.println(a));
		if(price.size()<1)
		{
		driver.findElement(By.cssSelector("[aria-label='Next']")).click();
		}
		}while(price.size()<1);
		}
	   private static String getPriceVeggie(WebElement s) {
		// TODO Auto-generated method stub
		String pricevalue = s.findElement(By.xpath("following-sibling::td[1]")).getText();
		return pricevalue;		
	}
}
