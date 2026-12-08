package OpenBrowser;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class Demo {
	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		
		
		
		driver.get("https://testautomationpractice.blogspot.com/");//Navigate to URL
		
		driver.manage().window().maximize();// Maximize windows

	//	driver.switchTo().newWindow(WindowType.TAB);
		
	//	driver.navigate().to("https://testautomationpractice.blogspot.com/");
	
		Thread.sleep(2000);// delay for 2 seconds
		
	//	driver.quit();
        WebElement EnterName= driver.findElement(By.xpath("//input[@placeholder='Enter Name']"));// 
        
         
		

	}
}