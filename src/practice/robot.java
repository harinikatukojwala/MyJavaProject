package practice;

import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;

public class robot {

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
		
		Actions A = new Actions(driver);
		
		WebElement P = driver.findElement(By.xpath("//*[@id=\"pim\"]/a/span"));
		
		A.moveToElement(P).perform();
		
		P.findElement(By.xpath("//*[@id=\"pim\"]/ul/li[2]/a/span")).click();
		
		driver.switchTo().frame(driver.findElement(By.id("rightMenu")));
		
		Thread.sleep(1000);
		
		driver.findElement(By.name("txtEmployeeId")).clear();
		
		Thread.sleep(1000);
		
		driver.findElement(By.name("txtEmployeeId")).sendKeys("519");
		driver.findElement(By.name("txtEmpLastName")).sendKeys("ragi");
		driver.findElement(By.name("txtEmpFirstName")).sendKeys("haritha");
		driver.findElement(By.name("txtEmpMiddleName")).sendKeys("redy");
		driver.findElement(By.name("txtEmpNickName")).sendKeys("hari");
		
		Thread.sleep(1000);
		
		A.moveToElement(driver.findElement(By.id("photofile"))).click().perform();
		
		StringSelection ss = new StringSelection("C:\\Users\\Admin\\eclipse-workspace\\BasicSelenium\\photos\\TomandJerry.JPG");
		
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(ss, null);
		
		Thread.sleep(1000);
		
		Robot R = new Robot();
		
		R.keyPress(KeyEvent.VK_CONTROL);
		R.keyPress(KeyEvent.VK_V);
		R.keyRelease(KeyEvent.VK_CONTROL);
		R.keyRelease(KeyEvent.VK_V);
		
		Thread.sleep(1000);
		
		R.keyPress(KeyEvent.VK_ENTER);
		R.keyRelease(KeyEvent.VK_ENTER);
		Thread.sleep(1000);
		driver.findElement(By.className("savebutton")).click();
		
		Thread.sleep(2000);
		
		driver.switchTo().defaultContent();							
	}

}
