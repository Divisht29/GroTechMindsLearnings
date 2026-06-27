package seleniumAssignments;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

//Write a Java program to launch the Chrome,Firefox,
//Edge browser using Selenium in a Java Project.

public class Assignment103 {
	
	
	public static void main(String[] args) {
		
		
		
		ChromeDriver Driver= new ChromeDriver();
		Driver.get("https://www.google.com/");
		
		Driver.close();
		
		FirefoxDriver Driver1= new FirefoxDriver();
		Driver1.get("https://www.firefox.com/");
		Driver1.close();
		
		EdgeDriver driver3= new EdgeDriver();
		driver3.get("https://www.edge.com/");
		driver3.close();
		
	}

}
