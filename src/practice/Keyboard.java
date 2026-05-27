package practice;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;

public class Keyboard {

	public static void main(String[] args) throws Exception {
		
		ChromeOptions opt = new ChromeOptions();
		opt.addArguments("--remote-allow-origins=*");
		WebDriver driver = new ChromeDriver(opt);
		
		driver.manage().window().maximize();
		
		driver.get("https://www.google.com/");
		
		driver.findElement(By.id("APjFqb")).sendKeys("bookmyshow movie tickets");
		
		Actions A = new Actions(driver);
		
		A.keyDown(Keys.BACK_SPACE).keyUp(Keys.BACK_SPACE).perform();
		
		Thread.sleep(1000);
		
		A.keyDown(Keys.BACK_SPACE).keyUp(Keys.BACK_SPACE).perform();
		
		Thread.sleep(1000);
		
		A.keyDown(Keys.BACK_SPACE).keyUp(Keys.BACK_SPACE).perform();
		
		Thread.sleep(1000);
		
		A.keyDown(Keys.BACK_SPACE).keyUp(Keys.BACK_SPACE).perform();
		
		Thread.sleep(1000);
		
		A.keyDown(Keys.CONTROL).sendKeys("a").keyUp(Keys.CONTROL).perform();
		
		Thread.sleep(1000);
		
		A.keyDown(Keys.DELETE).keyUp(Keys.DELETE).perform();

	}

}
