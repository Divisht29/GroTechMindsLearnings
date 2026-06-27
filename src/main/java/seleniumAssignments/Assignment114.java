package seleniumAssignments;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

//// Write a Selenium program to open Google.com and perform the
//following operations using the TagName locator (a tag):
//
//Print the text of the second link on the page.
//Print the text of all links present on the page.
public class Assignment114 {
	public static void main(String[] args) throws InterruptedException {
		
		
        ChromeDriver driver = new ChromeDriver();
		
		driver.get("https://www.google.com/");
		Thread.sleep(3000);
		driver.manage().window().maximize();
		
		Thread.sleep(3000);
		
		List<WebElement> e1= driver.findElements(By.tagName("a"));
		int count=e1.size();
		System.out.println(count);
		
		WebElement e2=	e1.get(2);
		 String text=    e2.getText();
		 System.out.println(text);
		
		
	}

}
