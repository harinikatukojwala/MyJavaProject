package practice;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;

public class DropDownselect {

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
		
		Thread.sleep(2000);
		
		WebElement DD = driver.findElement(By.id("location"));
		
		List<WebElement> alldds = DD.findElements(By.tagName("option"));
		
		System.out.println(alldds.size());
				
		Select S = new Select(DD);
		
		for(int i=1; i< alldds.size(); i++) {
			
			S.selectByIndex(0);
			Thread.sleep(1000);
			S.selectByIndex(i);
			Thread.sleep(1000);
		}
		
	}

}
