package newSeleniumProject.org.newSeleniumProject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class WindoHandlings {

	public static void main(String[] args) {
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
 
		driver.get("http://google.com");
		driver.navigate().to("https://rahulshettyacademy.com");
		driver.manage().window().maximize();
		driver.navigate().forward();
		driver.navigate().back();
		driver.navigate().refresh();
		
	}

}
