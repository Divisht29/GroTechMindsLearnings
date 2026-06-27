package package1.grotechmindsselenium;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AmazonSearchAutoSuggestion {
	
	
	public static void main(String[] args) throws InterruptedException {
		
		
		ChromeDriver driver = new ChromeDriver();
		driver .get("https://www.amazon.com");
		driver.manage().window().maximize();
		
		
		Thread.sleep(1000);
		
		
	
		WebElement e1 = driver.findElement(By.id("twotabsearchtextbox"));
		e1.sendKeys("toys");
		

		Thread.sleep(3000);
	
		
	 List<WebElement> e2= driver.findElements(By.xpath("//div[@role='rowgroup']/div/div"));
	 
	int count = e2.size();
	
	System.out.println(count);
	
	Thread.sleep(2000);
	e2.get(3).click();
	
	 

	}

}
