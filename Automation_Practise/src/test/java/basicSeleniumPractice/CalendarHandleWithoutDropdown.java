package basicSeleniumPractice;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CalendarHandleWithoutDropdown {

	public static void main(String[] args) throws InterruptedException {

		System.setProperty("webdriver.chrome.driver", ".\\Drivers\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().deleteAllCookies();
		driver.manage().window().maximize();
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(50));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(50));

		driver.get("https://webdriveruniversity.com/Datepicker/index.html");

		// below logic will work
		// if month & year together ex(December 2025)

		// click on calendar & date will pop up
		WebElement clkOnCalBox = driver.findElement(By.xpath("//div[@id='datepicker']"));
		clkOnCalBox.click();

		String monthAndYear = "July 2026";
		String day = "19";
		
		// select month & year

		while (true) {
			WebElement monthAndYearTxt = driver.findElement(By.xpath("//div[@class='datepicker-days']//th[@class='datepicker-switch']"));
			if (monthAndYearTxt.getText().equalsIgnoreCase(monthAndYear)) {
				break;
			}
			// to click on next to select future date
			WebElement nextBtn = driver.findElement(By.xpath("//div[@class='datepicker-days']//th[@class='next'][normalize-space()='»']"));
			nextBtn.click();

		}

		// selecting date
		//List<WebElement> allDate = driver.findElements(By.xpath("//div[@class='datepicker-days']//tr/td"));
		List<WebElement> allDate = driver.findElements(By.xpath("//td[@class='day']"));
		
		for (WebElement date : allDate) {
			if (date.getText().equalsIgnoreCase(day)) {
				date.click();
				break;
			}
		}

		Thread.sleep(5000);
		driver.quit();

	}

}
