package package1.grotechmindsselenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class AmazonDropDown {
	
	public static void main(String[] args) throws InterruptedException {
		
		ChromeDriver driver = new ChromeDriver();
		
		driver.get("https://www.amazon.in/");
		
		driver.manage().window().maximize();
		
		Thread.sleep(3000);
		
		
		WebElement element =driver.findElement(By.id("searchDropdownBox"));
		
		Thread.sleep(1000);
		Select s1 = new Select(element);
		Thread.sleep(2000);
		s1.selectByIndex(3);
		
		
		Thread.sleep(4000);
		driver.close();
		
		
		
		
	}

}
