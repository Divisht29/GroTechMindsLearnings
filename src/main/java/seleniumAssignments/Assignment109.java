package seleniumAssignments;


import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

////Write a Selenium program to open Google website
//use LinkText Locater to identify the following links:
//1)About
//2)Gmail
//3)Store
//4)Image  
//Print all these links using getText() method
//At Last ,click on Image then wait for 3 second and then close the browser.


public class Assignment109 {
	
	public static void main(String[] args) throws InterruptedException {
		
		ChromeDriver driver = new ChromeDriver();
		
		driver.get("https://www.google.com/");
		
		driver.manage().window().maximize();
		Thread.sleep(3000);
		
		
		
		
		
		WebElement e1=driver.findElement(By.linkText("About"));
		
		
		WebElement e2=driver.findElement(By.linkText("Store"));
		
		WebElement e3=driver.findElement(By.linkText("Gmail"));
		WebElement e4=driver.findElement(By.linkText("Images"));
		
		
		
		System.out.println(e1.getText());
		System.out.println(e2.getText());
		System.out.println(e3.getText());
		System.out.println(e4.getText());
		
		e4.click();
		
		Thread.sleep(3000);
		
		driver.close();
		
		
		
		
		
		
		     
		
		
	}

}
