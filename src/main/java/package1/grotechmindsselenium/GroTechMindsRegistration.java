package package1.grotechmindsselenium;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class GroTechMindsRegistration {
	
	public static void main(String[] args) throws InterruptedException {
		
		
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://grotechminds.com/registration/");
		driver.manage().window().maximize();
		Thread.sleep(10000);
		
		WebElement e1=driver.findElement(By.name("fname"));
		
		e1.sendKeys("Divisht");
		Thread.sleep(1000);
		
        WebElement e2=driver.findElement(By.name("lname"));
		
		e2.sendKeys("Adlakha");
		Thread.sleep(1000);
      WebElement e3=driver.findElement(By.name("email"));
		
		e3.sendKeys("Divisht29@gmail.com");
		Thread.sleep(1000);
		
		
      WebElement e5=driver.findElement(By.name("password"));
		
		e5.sendKeys("Shubhi1996@");
		
    WebElement e6=driver.findElement(By.name("gender"));
		
		e6.click();
		
		Thread.sleep(1000);
		
		
		WebElement bot = driver.findElement(By.id("chat-bot-message-close"));
		bot.click();
		
		WebElement skill = driver.findElement(By.id("select2-Skills-container"));
		Thread.sleep(1200);
		skill.click();

		WebElement searchBox =
		driver.findElement(By.xpath("//input[@class='select2-search__field']"));
		
		Thread.sleep(1200);
		
		searchBox.sendKeys("Technical");

		Thread.sleep(2200);
		
		searchBox.sendKeys(Keys.ENTER);
		
		WebElement country = driver.findElement(By.id("select2-Country-container"));
		country.click();
		Thread.sleep(2200);
		
		WebElement searchBoxC = driver.findElement(By.xpath("//input[@class='select2-search__field']"));
		searchBoxC.sendKeys("Ind");
		
		Thread.sleep(2200);
		
		searchBoxC.sendKeys(Keys.ENTER);
		
		WebElement pa = driver.findElement(By.id("Present-Address"));
		pa.sendKeys("Bhubaneswar-751024");
		
		Thread.sleep(2200);
		
		WebElement pea = driver.findElement(By.id("Permanent-Address"));
		pea.sendKeys("Bhubaneswar-751024");
		
		Thread.sleep(2200);
		
		WebElement religion = driver.findElement(By.id("select2-Relegion-container"));
		religion.click();
		
		Thread.sleep(2200);
		
		religion.sendKeys(Keys.ARROW_DOWN);
		religion.sendKeys(Keys.ARROW_DOWN);
		
		/*WebElement searchBoxR = driver.findElement(By.xpath("//input[@class='select2-search__field']"));
		searchBoxR.sendKeys("Hin");
		Thread.sleep(2200);
		searchBoxR.sendKeys(Keys.ENTER);
		*/
		
		WebElement pin = driver.findElement(By.id("Pincode"));
		pin.sendKeys("751024");
		
		driver.findElement(By.id("relocate")).click();
		
		Thread.sleep(4200);
		
		
		
		
	}


	
	
		
//		
	}


