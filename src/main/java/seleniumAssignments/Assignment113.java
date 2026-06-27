package seleniumAssignments;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

//Write a Selenium program to count all <input> tags 
//present on the JSAM webpage
//(HTML link shared on whatsapp .please check)
public class Assignment113 {
	
	public static void main(String[] args) throws InterruptedException {
		
		
		ChromeDriver driver = new ChromeDriver();
		
		driver.get("file:///C:/Users/divis/Downloads/learningHTML1 (1).html");
		
		
	     driver.manage().window().maximize();
	      Thread.sleep(2000);
	      
	      List<WebElement> e1=driver.findElements(By.tagName("input"));
	      
	    int count=      e1.size();
	    System.out.println(count);
	     
	      
	     
		
		
		
	}

} 
