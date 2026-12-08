package OpenBrowser;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Day_03 {

	public static void main(String[] args) {
		
	
		WebDriver drive =new ChromeDriver();
		
		drive.manage().window().maximize();
		
		drive.get("https://www.trian@tech/r");
		
		
		

	}

}
