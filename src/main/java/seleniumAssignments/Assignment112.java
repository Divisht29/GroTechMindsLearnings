package seleniumAssignments;

import java.sql.Driver;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

//Open Google.
//Locate the search box using className locater.
//Search for $tsla.
//Wait 3 seconds.
//Close the browser using driver.quit().
public class Assignment112 {
	
	public static void main(String[] args) throws InterruptedException {
		
		ChromeDriver driver = new ChromeDriver();
		
		driver.get("https://www.google.com/");
		
		driver.manage().window().maximize();
		Thread.sleep(2000);
		
	WebElement e1=	driver.findElement(By.className("gLFyf"));
	Thread.sleep(2000);
	e1.sendKeys("tesla");
	Thread.sleep(3000);
	e1.sendKeys(Keys.ENTER);
	Thread.sleep(4000);
	driver.quit();
		
		
		
	}

}
