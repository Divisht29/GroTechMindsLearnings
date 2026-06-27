package package1.grotechmindsselenium;

import org.openqa.selenium.chrome.ChromeDriver;

public class ChromeDriverMethods2 {
	
	public static void main(String[] args) throws InterruptedException {
		
		ChromeDriver driver = new ChromeDriver();
		
		driver .get("https://www.facebook.com");
		
		Thread.sleep(1000);
		
		String title =driver.getTitle();
		System.out.println(title);
		String url=driver.getCurrentUrl();
		System.out.println(url);
	}

}
