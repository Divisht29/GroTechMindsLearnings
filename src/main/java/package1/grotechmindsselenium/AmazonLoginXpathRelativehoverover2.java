package package1.grotechmindsselenium;
// fresh hoveover
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class AmazonLoginXpathRelativehoverover2 {
	
	public static void main(String[] args) throws InterruptedException {
		
		
		ChromeDriver driver = new ChromeDriver();
		
		driver.get("https://www.amazon.in/ap/signin?openid.return_to=https%3A%2F%2Fwww.amazon.in%2F%3F%26tag%3Dgooginhydr1-21%26ref%3Dnav_ya_signin%26adgrpid%3D171770161190%26hvpone%3D%26hvptwo%3D%26hvadid%3D714840681071%26hvpos%3D%26hvnetw%3Dg%26hvrand%3D5308704218472744133%26hvqmt%3De%26hvdev%3Dc%26hvdvcmdl%3D%26hvlocint%3D%26hvlocphy%3D9061999%26hvtargid%3Dkwd-3704926535%26hydadcr%3D18657_2389208%26mcid%3Da684625856e53b7aba1406fdfbcd950e%26hvocijid%3D5308704218472744133--%26hvexpln%3D0%26gad_source%3D1&openid.identity=http%3A%2F%2Fspecs.openid.net%2Fauth%2F2.0%2Fidentifier_select&openid.assoc_handle=inflex&openid.mode=checkid_setup&openid.claimed_id=http%3A%2F%2Fspecs.openid.net%2Fauth%2F2.0%2Fidentifier_select&openid.ns=http%3A%2F%2Fspecs.openid.net%2Fauth%2F2.0");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		
		
		WebElement e1=driver.findElement(By.xpath("//input[@type='email']"));
		
		Thread.sleep(2000);
		e1.sendKeys("jaidkasaumya@gmail.com");
		
		WebElement e2= driver.findElement(By.xpath("//input[@type='submit']"));
		Thread.sleep(2000);
		e2.sendKeys(Keys.ENTER);
		
		;
		WebElement e3= driver.findElement(By.xpath("//input[@type='password']"));
		
		Thread.sleep(2000);
		e3.sendKeys("Mylifesd@2926");
		
	
    WebElement e4= driver.findElement(By.xpath("//input[@id='signInSubmit']"));
       Thread.sleep(2000);
		e4.sendKeys(Keys.ENTER);
		

    WebElement e5 = driver.findElement(By.xpath("//span[@class='nav-line-2 ']"));

    

      
      Actions a1= new Actions(driver);
      a1.moveToElement(e5).perform();

		
		
		
	}

}
