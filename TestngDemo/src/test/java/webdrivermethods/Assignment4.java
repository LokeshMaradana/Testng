package webdrivermethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Assignment4{
	WebDriver driver;
	@BeforeMethod
	public  void setup() {
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get(" https://emicalculator.net/");

	}
	@Test
	public void EmiCalculator() {
		Actions actions = new Actions(driver);
actions.dragAndDropBy(driver.findElement
		(By.xpath("(//span[@class='ui-slider-handle ui-corner-all ui-state-default'])[1]")),240,0)
		.build()
		.perform();
/*
 * actions.dragAndDrop(driver.findElement(By.
 * xpath("//span[@class='ui-slider-handle ui-corner-all ui-state-default'])[2]")
 * )) .pause(3000) .perform(); actions.dragAndDrop(driver.findElement(By.
 * xpath("//span[@class='ui-slider-handle ui-corner-all ui-state-default'])[2]")
 * )) .pause(3000).click() .build().perform();
 */
				
	}
	
	/*
	 * @AfterMethod public void close() { driver.quit(); }
	 */
}