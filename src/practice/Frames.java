package practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class Frames {

	public static void main(String[] args) throws Exception {
		
		ChromeOptions opt = new ChromeOptions();
		opt.addArguments("--remote-allow-origins=*");
		WebDriver driver = new ChromeDriver(opt);
		
		driver.manage().window().maximize();
		
		driver.get("file:///C:/Harini/VCube%20training/Selenium%20Elements-20260430T051837Z-3-001/Selenium%20Elements/Frames.html");
		
		Thread.sleep(1000);
		
		driver.switchTo().frame(2);
		
		driver.findElement(By.linkText("T & J")).click();
		
		driver.switchTo().defaultContent();

	}

}
