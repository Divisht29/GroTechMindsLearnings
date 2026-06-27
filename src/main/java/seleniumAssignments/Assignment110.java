package seleniumAssignments;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

////Write a Selenium program to open Amazon.in website.
//Use PartialLinkText locator to identify the "Fashion" link.
//Print the link text and click on it.

public class Assignment110 {
	
	public static void main(String[] args) throws InterruptedException {
		
		ChromeDriver driver = new ChromeDriver();
		
		driver.get("https://www.amazon.in/?&tag=googhydrabk1-21&ref=pd_sl_7hz2t19t5c_e&adgrpid=155259815513&hvpone=&hvptwo=&hvadid=808942225170&hvpos=&hvnetw=g&hvrand=726813196065615471&hvqmt=e&hvdev=c&hvdvcmdl=&hvlocint=&hvlocphy=9061995&hvtargid=kwd-10573980&hydadcr=14453_2459472&gad_source=1");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		
		
		
		WebElement e1=driver.findElement(By.partialLinkText("Fash"));
		System.out.println(e1.getText());
		
		Thread.sleep(1000);
		WebElement e2=driver.findElement(By.linkText("Fashion"));
		
		
		System.out.println(e2.getText());
		Thread.sleep(3000);
		
		e1.click();
		
		
		Thread.sleep(1000);
		driver.quit();
		
		
		
		
		
	}

}
