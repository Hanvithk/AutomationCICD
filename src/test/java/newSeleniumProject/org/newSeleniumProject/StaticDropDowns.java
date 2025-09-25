package newSeleniumProject.org.newSeleniumProject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class StaticDropDowns {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.navigate().to("https://rahulshettyacademy.com/dropdownsPractise/");
		driver.manage().window().maximize();

		WebElement staticDropdown = driver.findElement(By.id("ctl00_mainContent_DropDownListCurrency"));
		
		Select dropdowns = new Select(staticDropdown);
		dropdowns.selectByIndex(1);
		System.out.println(dropdowns.getFirstSelectedOption().getText());
		
		dropdowns.selectByVisibleText("AED");
		System.out.println(dropdowns.getFirstSelectedOption().getText());
		
		dropdowns.selectByValue("INR");
		System.out.println(dropdowns.getFirstSelectedOption().getText());
		
	}

}
