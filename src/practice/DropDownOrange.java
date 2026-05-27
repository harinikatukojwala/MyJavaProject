package practice;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;

public class DropDownOrange {

	public static void main(String[] args) throws Exception {
		
		ChromeOptions opt = new ChromeOptions();
		opt.addArguments("--remote-allow-origins=*");
		WebDriver driver = new ChromeDriver(opt);
		
		driver.manage().window().maximize();
		
		driver.get("http://127.0.0.1/orangehrm-2.5.0.2/login.php");
		
		driver.findElement(By.name("txtUserName")).sendKeys("selenium");
		driver.findElement(By.name("txtPassword")).sendKeys("ragiharuni");
		driver.findElement(By.name("Submit")).click();
		
		Thread.sleep(1000);
		
//		Actions A = new Actions(driver);
//		
//		WebElement P = driver.findElement(By.xpath("//*[@id=\"pim\"]/a/span"));
//		
//		A.moveToElement(P).perform();
//		
//		Thread.sleep(1000);
//		
//		P.findElement(By.xpath("//*[@id=\"pim\"]/ul/li[1]/a/span")).click();

		driver.switchTo().frame(driver.findElement(By.id("rightMenu")));
		
		Thread.sleep(1000);
		
		WebElement DD = driver.findElement(By.id("loc_code"));
		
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
