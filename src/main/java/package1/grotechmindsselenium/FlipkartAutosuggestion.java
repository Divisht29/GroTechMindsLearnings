package package1.grotechmindsselenium;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FlipkartAutosuggestion {
	public static void main(String[] args) throws InterruptedException {
		
ChromeDriver driver = new ChromeDriver();
		
		driver.get("https://www.flipkart.com");
		
		driver.manage().window().maximize();
		
		Thread.sleep(3000);
		
		
		WebElement element =driver.findElement(By.xpath("//span[@role='button']"));
		Thread.sleep(1000);
		element.click();
		
		WebElement element2 =driver.findElement(By.name("q"));
		
		element2.sendKeys("shoe");
		
		List<WebElement>  element3= driver.findElements(By.xpath("//form/ul/li"));
		
		element3.get(0).click();
		
		
	}

}
