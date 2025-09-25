package newSeleniumProject.org.newSeleniumProject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Dropdown {

		public void pagedropdowns() throws InterruptedException {
			
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.spicejet.com/");
		driver.manage().window().maximize();
		driver.findElement(By.className("css-1cwyjr8 r-homxoj r-ubezar r-10paoce r-13qz1uu")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@value ='Agartala (IXA)']")).click();
		//driver.findElement(By.linkText("//div[text()= 'Agartala']")).click();
		driver.close();
		
		
	}
}
