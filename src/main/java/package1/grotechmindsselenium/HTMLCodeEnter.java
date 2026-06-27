package package1.grotechmindsselenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HTMLCodeEnter {
	
	
	public static void main(String[] args) throws InterruptedException {
		
		
		ChromeDriver driver=new ChromeDriver();
		
		driver.get("file:///C:/Users/divis/Downloads/learningHTML1.html");
		
		Thread.sleep(3000);
		driver.manage().window().maximize();
		Thread.sleep(3000);
	WebElement e1=	driver.findElement(By.tagName("a"));
	Thread.sleep(1000);
	e1.click();
		

	}
	
}
