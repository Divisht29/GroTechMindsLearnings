package seleniumAssignments;

import org.openqa.selenium.chrome.ChromeDriver;

//Wap on below Browser Methods:
//Launch Chrome.
//Open Facebook.
//Print:
//Title
//Current URL
//quit the browser.
public class Assignment106 {
	
	public static void main(String[] args) throws InterruptedException {
		
		
		ChromeDriver driver = new ChromeDriver();
		
		 driver.get("https://facebook.com/");
		 
		 Thread.sleep(3000);
	         String s=driver.getTitle();
	
	           System.out.println(s);
	           
	           String s1=driver.getCurrentUrl();
	           System.out.println(s1);
	           
	           driver.quit();
		
		
	}

}
