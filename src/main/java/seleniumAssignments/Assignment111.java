package seleniumAssignments;

import java.sql.Driver;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

////Open Google.
//Identify the search box using TagName.
//Enter "grotechminds".
//Press Enter.
//quit()
public class Assignment111 {
	
	public static void main(String[] args) throws InterruptedException {
		
		ChromeDriver driver = new ChromeDriver();
		
		driver.get("https://www.google.com/");
		
		driver.manage().window().maximize();
		Thread.sleep(2000);
		
	WebElement e1=	driver.findElement(By.tagName("textarea"));
	Thread.sleep(2000);
	e1.sendKeys("grotechminds");
	Thread.sleep(2000);
	e1.sendKeys(Keys.ENTER);
	Thread.sleep(4000);
	driver.quit();
		
		
		
	}

}
