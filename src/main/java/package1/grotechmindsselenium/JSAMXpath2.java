package package1.grotechmindsselenium;

import java.sql.Driver;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class JSAMXpath2 {
	
	public static void main(String[] args) throws InterruptedException {
		
		ChromeDriver driver = new ChromeDriver();
		
		driver.get("file:///C:/Users/divis/Downloads/learningHTML1%20(1).html");
		
		driver.manage().window().maximize();
		Thread.sleep(1000);
		
		WebElement e1=driver.findElement(By.xpath("((/html/body/form)[2]/input)[1]"));
		
		
		Thread.sleep(2000);
		e1.click();
		
   WebElement link=driver.findElement(By.xpath("//a"));
		
		Thread.sleep(1000);
		link.click();
		
		
    
		
		
		
		
	}

}
