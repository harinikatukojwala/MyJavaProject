package practice;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class Checkbox {

	public static void main(String[] args) throws Exception {
		
		ChromeOptions opt = new ChromeOptions();
		opt.addArguments("--remote-allow-origins=*");
		WebDriver driver = new ChromeDriver(opt);
		
		driver.manage().window().maximize();
		
		driver.get("file:///C:/Harini/VCube%20training/Selenium%20Elements-20260430T051837Z-3-001/Selenium%20Elements/Country%20Check%20box.html");
		
		Thread.sleep(1000);
		
		WebElement F = driver.findElement(By.tagName("form"));
		
		List<WebElement> cbs = F.findElements(By.tagName("input"));
		
		System.out.println(cbs.size());
		
		for(int i=1; i<= cbs.size(); i++) {
			
			driver.findElement(By.xpath("/html/body/form/input["  +i  +"]")).click();
		}

	}

}
