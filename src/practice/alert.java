package practice;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class alert {

	public static void main(String[] args) throws Exception {
		
		ChromeOptions opt = new ChromeOptions();
		opt.addArguments("--remote-allow-origins=*");
		WebDriver driver = new ChromeDriver(opt);
		
		driver.manage().window().maximize();
		
		driver.get("file:///C:/Harini/VCube%20training/Selenium%20Elements-20260430T051837Z-3-001/Selenium%20Elements/AlertsOkCancel.html");
		
		Thread.sleep(1000);
		
		driver.findElement(By.xpath("/html/body/button")).click();
		
		Thread.sleep(1000);
		
		Alert K = driver.switchTo().alert();
		
		Thread.sleep(1000);
		
		K.accept();
		
		// System.out.println(K.getText());    // no such alert exception
		
	}

}
