package seleniumAssignments;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

//Write a Selenium program to automate the Amazon login page using
//findElement(), sendKeys(), and click() methods
public class Assignment108 {
	
	public static void main(String[] args) throws InterruptedException {
		
		ChromeDriver driver = new ChromeDriver();
		
	          driver.get("https://www.amazon.in/?&tag=googhydrabk1-21&ref=pd_sl_5szpgfto9i_e&adgrpid=155259813593&hvpone=&hvptwo=&hvadid=809000348074&hvpos=&hvnetw=g&hvrand=10014725505922965120&hvqmt=e&hvdev=c&hvdvcmdl=&hvlocint=&hvlocphy=9062031&hvtargid=kwd-64107830&hydadcr=14452_2459470&gad_source=1");
	          
	          driver.manage().window().maximize();
	          
	          
	          Thread.sleep(1000);
	       WebElement e1=   driver.findElement(By.linkText("Mobiles"));
	       
	       Thread.sleep(3000);
	       e1.click();
	}

}
