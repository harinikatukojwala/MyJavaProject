package practice;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;

public class CheckList {

	public static void main(String[] args) throws Exception {
		
		ChromeOptions opt = new ChromeOptions();
		opt.addArguments("--remote-allow-origins=*");
		WebDriver driver = new ChromeDriver(opt);
		
		driver.manage().window().maximize();
		
		driver.get("file:///C:/Harini/VCube%20training/Selenium%20Elements-20260430T051837Z-3-001/Selenium%20Elements/Country%20Name.Htm");
		
		Thread.sleep(1000);
		
		WebElement CL = driver.findElement(By.id("CheckList"));
		
		List<WebElement> allcls = CL.findElements(By.tagName("option"));
		
		System.out.println(allcls.size());
		
		Select S = new Select(CL);
		
		for(int i=0; i < allcls.size(); i++) {
			
			S.selectByIndex(i);
		}
	
	}

}
