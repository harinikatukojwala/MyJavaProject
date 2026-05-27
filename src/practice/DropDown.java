package practice;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class DropDown {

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
		
		System.out.println("Number of elements in dropdown: "+alldds.size());
		
		for(int h=0; h<alldds.size(); h++) {
			
			System.out.println(alldds.get(h).getText());
		}
		
		
		
	}

}
