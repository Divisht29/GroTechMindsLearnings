package package1.grotechmindsselenium;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;



public class googleSearchAutoSuggestion {
	
	
	public static void main(String[] args) throws InterruptedException {
		
		
		ChromeDriver driver = new ChromeDriver();
		driver .get("https://www.google.com");
		
		
		Thread.sleep(1000);
		
		WebElement e1 = driver.findElement(By.name("q"));
		e1.sendKeys("india");
		Thread.sleep(2000);

	     List<WebElement> e2 = driver.findElements(By.xpath("//ul[@role='listbox']/li"));
	     
	    int count = e2.size();
	    System.out.println(count);
	    
	    
	    e2.get(count-10).click();

	}

}


