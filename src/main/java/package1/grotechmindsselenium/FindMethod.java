package package1.grotechmindsselenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FindMethod {
	
	public static void main(String[] args) throws InterruptedException {
		
		
		ChromeDriver driver = new ChromeDriver();
		driver .get("https://www.google.com");
		
		
		Thread.sleep(1000);
		
		WebElement e1 = driver.findElement(By.id("APjFqb"));
		e1.sendKeys("World map");
		Thread.sleep(3000);
		driver.quit();
		
	}

}
