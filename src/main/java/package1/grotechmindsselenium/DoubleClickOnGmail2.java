package package1.grotechmindsselenium;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DoubleClickOnGmail2 {
	
	public static void main(String[] args) throws InterruptedException {
		
		
		ChromeDriver driver = new ChromeDriver();
		
		driver.get("https://grotechminds.com/registeration-form/");// grotechminds -Registration form
		
		driver.manage().window().maximize();
		
		Thread.sleep(3000);
		
		WebElement e1= driver.findElement(By.id("firstName"));
		e1.sendKeys("Divisht");
		Thread.sleep(2000);
		
		Actions a1 = new Actions(driver);
		a1.doubleClick(e1).perform();
		
		
				
		
	}

}
