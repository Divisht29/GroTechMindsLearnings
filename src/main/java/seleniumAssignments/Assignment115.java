package seleniumAssignments;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

//Write a Selenium program to open Google.com
//1) locate all links using the TagName locator (a), 
//2)count the total number of links
//3) print the URL (href attribute) of each link
public class Assignment115 {
	public static void main(String[] args) throws InterruptedException {
		
		 ChromeDriver driver = new ChromeDriver();
			
			driver.get("https://www.google.com/");
			Thread.sleep(3000);
			driver.manage().window().maximize();
			
			
			
		List<WebElement> list=	driver.findElements(By.tagName("a"));
		int count = list.size();
		System.out.println(count);
		
		
		for(int i=0;i<count;i++) {
		         
			WebElement e2=	list.get(i);
			Thread.sleep(1000);
			 String url=    e2.getAttribute("href");
			 System.out.println(url);
			
			 driver.close();
		      
		
		}
		
	}

}
