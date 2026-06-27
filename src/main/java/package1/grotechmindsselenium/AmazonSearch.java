package package1.grotechmindsselenium;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AmazonSearch {
	
	
	public static void main(String[] args) throws InterruptedException {
		
		
		ChromeDriver driver = new ChromeDriver();
		driver .get("https://www.amazon.com");
		
		
		Thread.sleep(1000);
		
		WebElement e1 = driver.findElement(By.id("twotabsearchtextbox"));
		e1.sendKeys("toys");
		e1.sendKeys(Keys.ENTER);

		Thread.sleep(3000);
		driver.quit();

	}

}
