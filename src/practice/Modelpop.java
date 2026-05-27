package practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class Modelpop {

	public static void main(String[] args) throws Exception {
		
		ChromeOptions opt = new ChromeOptions();
		opt.addArguments("--remote-allow-origins=*");
		WebDriver driver = new ChromeDriver(opt);
		
		driver.manage().window().maximize();
		
		driver.get("https://www.w3schools.com/w3css/tryit.asp?filename=tryw3css_modal");
		Thread.sleep(2000);
		
		driver.switchTo().frame(driver.findElement(By.id("iframeResult")));
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("/html/body/div/button")).click();
		
		driver.switchTo().activeElement();
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//*[@id=\"id01\"]/div/div/span")).click();

	}

}
