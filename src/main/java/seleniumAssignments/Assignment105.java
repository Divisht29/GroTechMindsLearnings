package seleniumAssignments;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
////WAP to 
//Launch Chrome browser.
//Open https://grotechminds.com/.
//Wait for 3 seconds.
//Close the browser.
public class Assignment105 {
	
	public static void main(String[] args) throws InterruptedException {
		
		ChromeDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		driver.get("https://grotechminds.com/");
	
		Thread.sleep(7000);
		
		
		
		driver.close();
		
	}

}
