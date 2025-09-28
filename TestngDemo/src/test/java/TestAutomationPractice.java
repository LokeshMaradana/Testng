import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.ProtocolException;
import java.net.URL;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class TestAutomationPractice {

	WebDriver driver;
	WebDriverWait wait;
	@BeforeMethod
	public void setUp()
	{
		driver=new ChromeDriver();

		driver.get("https://testautomationpractice.blogspot.com/");

		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	}
	@Test(enabled=false)
	public void multipeWindowHandleTest() throws InterruptedException 
	{
		//  GUI Elements
		driver.findElement(By.id("name")).sendKeys("lokesh");
		driver.findElement(By.id("email")).sendKeys("lokeshmaradana78@gmail.com");
		driver.findElement(By.id("phone")).sendKeys("9908742938");
		driver.findElement(By.id("male")).click();
		driver.findElement(By.id("sunday")).click();	

		//country drop down
		WebElement element=driver.findElement(By.id("country"));
		Select select = new Select(element);
		//select.selectByVisibleText("India")

		List<WebElement> allItems=select.getOptions();

		System.out.println("No of countries "+(allItems.size()));

		for(int i=0;i<=allItems.size()-1;i++)
		{
			System.out.println(allItems.get(i).getText());
		}


		//colors drop down
		WebElement color=driver.findElement(By.xpath("//select[@id='colors']"));
		Select color1=new Select(color);
		color1.selectByValue("red");

		List<WebElement> allSelect=color1.getOptions();
		int size=allSelect.size();

		System.out.println("Total No of Colors"+size);

		for(int i=0;i<size;i++) {
			System.out.println(allSelect.get(i).getText());	
		}

		//Date Picker
		driver.findElement(By.xpath("//input[@id='datepicker']")).sendKeys("15/05/2000");

		WebElement e0=driver.findElement(By.xpath("//input[@id='txtDate']"));
		e0.click();

		WebElement e1=driver.findElement(By.xpath("//select[@class='ui-datepicker-month']"));
		Select month=new Select(e1);
		month.selectByValue("4");

		WebElement e2=driver.findElement(By.xpath("//select[@class='ui-datepicker-year']"));
		Select year=new Select(e2);
		year.selectByValue("2015");

		WebElement e3=driver.findElement(By.xpath("//a[text()='15']"));
		e3.click();
		//Select date2=new Select(e3);
		//date2.selectByValue("15");
		driver.findElement(By.id("start-date")).sendKeys("20-12-1999");
		driver.findElement(By.id("end-date")).sendKeys("16-09-2025");
		driver.findElement(By.xpath("//button[text()='Submit']")).click();

		//Mouse Hover
		Actions action=new Actions(driver);

		action.moveToElement(driver.findElement(By.xpath("//button[text()='Point Me']")))
		.pause(3000)
		.click(driver.findElement(By.xpath("//a[text()='Mobiles']")))
		.build()
		.perform();

		//Alerts & Popups
		driver.findElement(By.xpath("//button[text()='Simple Alert']")).click();
		Alert alert=driver.switchTo().alert();
		String actUsernameAlertText=alert.getText();

		//validation of alert text
		Assert.assertEquals(actUsernameAlertText, "I am an alert box!");


		//click ok on alert

		alert.accept();


		// Double Click
		Actions dc=new Actions(driver);

		dc.doubleClick(driver.findElement(By.xpath("//button[text()='Copy Text']"))).pause(2000).build().perform();


		//Drag and Drop
		Actions action1=new Actions(driver);

		action1.dragAndDrop(driver.findElement(By.xpath("//div[@id='draggable']")), 
				driver.findElement(By.xpath("//div[@id='droppable']")))
		.build()
		.perform();


		//slider
		Actions actions = new Actions(driver);

		WebElement element1 = driver.findElement(By.xpath("//span[@class='ui-slider-handle ui-corner-all ui-state-default']"));

		actions.dragAndDropBy(element1, 15,0).pause(3000).build().perform();

		//Tabs
		driver.findElement(By.xpath("//*[@class='wikipedia-search-input']")).sendKeys("Lokesh");
		driver.findElement(By.xpath("//input[@class='wikipedia-search-button']")).click();


		//Upload Files	
		WebElement uploadInput=driver.findElement(By.xpath("//input[@id='singleFileInput']"));

		uploadInput.sendKeys("C:\\Users\\pavan\\OneDrive\\Pictures\\pavan1.JPG");

		//driver.findElement(By.xpath("//button[text()='Upload Single File']")).click();

		JavascriptExecutor js=(JavascriptExecutor) driver;
		js.executeScript("arguments[0].click();", driver.findElement(By.xpath("//button[text()='Upload Single File']")));

		Assert.assertEquals(driver.findElement(By.xpath("//p[text()='Single file selected: pavan1.JPG, Size: 80827 bytes, Type: image/jpeg']")).getText(), "Single file selected: pavan1.JPG, Size: 80827 bytes, Type: image/jpeg");


		//Static Web Table
		String part1="//table/tbody/tr[";
		String part2="]/td[";
		String part3="]";

		for(int i=1;i<=7;i++)
		{
			for(int j=1;j<=4;j++)
			{
				System.out.print(driver.findElement(By.xpath(part1+i+part2+j+part3)).getText()+"\t");
			}
			System.out.println();
		}

		//Dynamic Web Table
		WebElement  table=driver.findElement(By.xpath("//div[@class='column-center-inner']"));

		List<WebElement> rows=table.findElements(By.tagName("tr"));

		for(WebElement row:rows)
		{
			List<WebElement>  cols=row.findElements(By.tagName("td"));
			for(WebElement col:cols)
			{
				System.out.print(col.getText()+"\t");	
			}
			System.out.println();
		}

		//Dynamic Button
		driver.findElement(By.xpath("//button[contains(text(),'ST')]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[contains(text(),'ST')]")).click();
		Thread.sleep(2000);
	}
	
	@Test(enabled=false)
	public void uploadmultiplefiles() throws InterruptedException 
	{
		WebElement uploadInputs=driver.findElement(By.xpath("//input[@id='multipleFilesInput']"));

		String p1="C:\\Users\\pavan\\OneDrive\\Pictures\\IMG_2189.PNG";
		String p2="C:\\Users\\pavan\\OneDrive\\Pictures\\IMG_E0052.JPG";
		uploadInputs.sendKeys(p1+"\n"+p2);
		driver.findElement(By.xpath("//button[text()='Upload Multiple Files']")).click();

	}
	
	@Test(enabled=false)	
	public void scrolldown() {
		driver.findElement(By.cssSelector("input[id='comboBox']")).click();
		List<WebElement> elements=driver.findElements(By.xpath("//div[@id='dropdown']//div"));
		System.out.println(elements.size());
		for(WebElement e1: elements) {
			 System.out.println(e1.getText());
			String s=e1.getText();
			if(s.equals("Item 50")) {
				e1.click();
				break;
			}
		}
	}
	
	@Test(enabled=false)
	public void brokenlinks() throws IOException {
		List<WebElement> allLinks=driver.findElements(By.tagName("a"));
		URL url=null;
		HttpURLConnection connection=null;

		for(WebElement link:allLinks) {
			String path=link.getAttribute("href");	
			try {
				url=new URL(path);
			}catch(MalformedURLException e) {
				continue;
			}
			try {
				connection=(HttpURLConnection)url.openConnection();
				// here all the url objects come
				//we have do send request by using object
				connection.setRequestMethod("HEAD");
				connection.connect();
			}catch(ProtocolException e) {
				continue;
			}
			int responseCode=connection.getResponseCode();
			if(responseCode>=400) {
				System.out.println("Broken link" +link.getText()+"Status code is "+responseCode);

			}
			else {
				System.out.println("Valid link"+link.getText()+" Status Code"+responseCode);

			}
		}
	}
	
	@Test(enabled=true)
	public void laptoplinks() {
		List<WebElement> forAllLinks=driver.findElements(By.xpath("//div[@id='laptops']//child::a"));
		System.out.println("TotalLinksPresent" +forAllLinks.size());
//		for(WebElement link:forAllLinks) {
//			link.click();
//			driver.navigate().back();
//		}
		for(int i=0;i<=forAllLinks.size()-1;i++) {
			System.out.println(forAllLinks.get(i).getText());
			WebElement e=forAllLinks.get(i);
			e.click();
			driver.navigate().back();
		}
		
}
	@AfterMethod
	public void teardown() {

		try {
			Thread.sleep(5000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		//driver.quit();


	}

}