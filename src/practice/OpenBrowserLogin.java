package practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;

public class OpenBrowserLogin {

	public static void main(String[] args) throws Exception {
			
		ChromeOptions opt = new ChromeOptions();
		opt.addArguments("--remote-allow-origins=*");
		WebDriver driver = new ChromeDriver(opt);
		
		driver.manage().window().maximize();
		
		driver.get("https://adactinhotelapp.com/index.php");
		
		driver.findElement(By.id("username")).sendKeys("arunkatuku86");
		
		Thread.sleep(2000);
		
		driver.findElement(By.id("password")).sendKeys("cypress");
		
		Thread.sleep(2000);
		
		driver.findElement(By.id("login")).click();
		
		Actions A = new Actions(driver);
		
		WebElement W = driver.findElement(By.linkText("Booked Itinerary"));
		
		A.contextClick(W).perform();
		
	}

}
