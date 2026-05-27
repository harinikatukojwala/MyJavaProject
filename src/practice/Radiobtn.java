package practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class Radiobtn {

	public static void main(String[] args) throws Exception {
		
		ChromeOptions opt = new ChromeOptions();
		opt.addArguments("--remote-allow-origins=*");
		WebDriver driver = new ChromeDriver(opt);
		
		driver.manage().window().maximize();
		
		driver.get("file:///C:/Harini/VCube%20training/Selenium%20Elements-20260430T051837Z-3-001/Selenium%20Elements/Gender%20Radio%20%20Button%20-%20Copy.html");
		
		Thread.sleep(1000);
		
		driver.findElement(By.xpath("/html/body/form/input[2]")).click();

	}

}
