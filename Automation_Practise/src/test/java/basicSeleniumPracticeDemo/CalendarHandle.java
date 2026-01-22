package basicSeleniumPracticeDemo;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class CalendarHandle {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", ".\\Drivers\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().deleteAllCookies();
		driver.manage().window().maximize();
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(50));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(50));

		// driver.get("https://testautomationpractice.blogspot.com/#");

		/*
		  //Below logic will work if there is dropdown for month & year 
		  // clicking on box to open calender WebElement calBox =
		  driver.findElement(By.xpath("//input[@id='txtDate']")); calBox.click();
		 
		 * String targetMnt ="Nov"; 
		 * String targetYear ="2027"; 
		 * String targetDay ="15";
		  
		 
		 * //selecting month WebElement month =
		 driver.findElement(By.xpath("//select[@aria-label='Select month']")); Select
		  mntDropdown = new Select(month); mntDropdown.selectByVisibleText(targetMnt);
		  
		 * //Selecting year WebElement year =
		  driver.findElement(By.xpath("//select[@aria-label='Select year']")); Select
		  yearDropdown = new Select(year);
		  yearDropdown.selectByVisibleText(targetYear);
		  
		 * //getting all date List<WebElement> date = driver.findElements(By.xpath( "//table[@class='ui-datepicker-calendar']//tr//td//a")); 
		 for(WebElement allDate:date) { if(allDate.getText().equalsIgnoreCase(targetDay)) {
		 allDate.click(); } }
		 
		 */

		driver.get("https://webdriveruniversity.com/Datepicker/index.html");

		// click cal box to open
		WebElement calBox = driver.findElement(By.xpath("//div[@id='datepicker']"));
		calBox.click();

		// target month and year
		// below logic will work
		// if month & year together ex(December 2025)
		String targetMntAndYear = "November 2027";
		String targetDay = "15";

		while (true) {
			WebElement currrentMntAndYear = driver.findElement(By.xpath("//div[@class='datepicker-days']//th[@class='datepicker-switch']"));
			if (currrentMntAndYear.getText().equalsIgnoreCase(targetMntAndYear)) {
				break;
			} 
			else {
				// next button to click continue
				WebElement nextBtn = driver.findElement(By.xpath("//div[@class='datepicker-days']//th[@class='next'][normalize-space()='»']"));
				nextBtn.click();
			}

		}
		// selecting date
		List<WebElement> date = driver.findElements(By.xpath("//td[@class='day']"));
		for (WebElement allDate : date) {
			if (allDate.getText().equalsIgnoreCase(targetDay)) {
				allDate.click();
				break;
			}
		}

	}

}
