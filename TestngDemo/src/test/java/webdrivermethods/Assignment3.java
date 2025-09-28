package webdrivermethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Assignment3{
	WebDriver driver;
	@BeforeMethod
	public  void setup() {
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com/");

	}
	@Test
	public void flipkart() {
		Actions actions = new Actions(driver);
		actions.moveToElement(driver.findElement(By.xpath("//span[text()='Fashion']")))
		.pause(3000)
		.perform();
		actions.moveToElement(driver.findElement(By.xpath("//a[text()='Women Ethnic']")))
		.pause(3000)
		.perform();
		actions.moveToElement(driver.findElement(By.xpath("//a[text()='Women Sarees']")))
		.pause(3000).click()
		.build().perform();
				
	}
	
@AfterMethod
public void close() {
	driver.quit();
}
}