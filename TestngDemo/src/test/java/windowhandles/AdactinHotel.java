package windowhandles;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class AdactinHotel {

	WebDriver driver;
	@BeforeMethod
	public  void setup() throws InterruptedException {

		driver= new ChromeDriver();

		driver.manage().window().maximize();
	}
	@Test
	public void login() throws InterruptedException {

		driver.get("https://adactinhotelapp.com/");

		System.out.println(driver.getTitle());


		driver.findElement(By.xpath("//img[@src='img/google-play.png']")).click();

		String homepagewindowhandle = driver.getWindowHandle();

		Set<String>  allWindowIds=driver.getWindowHandles();

		Thread.sleep(3000);
		for(String windowId: allWindowIds)
		{

			driver.switchTo().window(windowId);

			//condition check -> wheter i'm switch
			if(driver.getTitle().equals("Not Found"))
			{
				break;
			}

		}
		driver.findElement(By.xpath("//input[@name='q']")).sendKeys("selenium");

		Thread.sleep(3000);
		driver.findElement(By.xpath("//input[@type='submit']")).click();
		System.out.println(driver.getWindowHandle());

		Thread.sleep(3000);


		driver.switchTo().window(homepagewindowhandle);
System.out.println(driver.getTitle());
		Thread.sleep(3000);
	}
		@AfterMethod
public void close() {
	

		driver.quit();
	}

	}

