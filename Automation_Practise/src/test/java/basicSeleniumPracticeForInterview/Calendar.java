package basicSeleniumPracticeForInterview;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;

public class Calendar {

	public static void main(String[] args) {
		
		System.setProperty("webdriver.edge.driver", ".\\Drivers\\msedgedriver.exe");
		WebDriver driver = new EdgeDriver();
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(50));
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(50));
		driver.manage().window().maximize();

/*
		driver.get("https://testautomationpractice.blogspot.com/#");
		
		//Below logic will work if there is dropdown for month & year & under select tag
		//click to open calendar box
		WebElement calendarBox = driver.findElement(By.xpath("//input[@id='txtDate']"));
		calendarBox.click();
		
		String targetMonth = "Jul";
		String targetYear = "2035";
		String targetDay = "20";
		//select month
		WebElement month = driver.findElement(By.xpath("//select[@aria-label='Select month']"));
		Select selectMonth = new Select(month);
		selectMonth.selectByVisibleText(targetMonth);
		
		//select year
		WebElement year = driver.findElement(By.xpath("//select[@aria-label='Select year']"));
		Select selectYear = new Select(year);
		selectYear.selectByVisibleText(targetYear);
		
		//getting all date
		List<WebElement> date = driver.findElements(By.xpath("//table[@class='ui-datepicker-calendar']//td/a"));
		for(WebElement allDate:date) {
			if(allDate.getText().equalsIgnoreCase(targetDay)) {
				allDate.click();
				break;
			}
		}
		
*/
		
		
		driver.get("https://webdriveruniversity.com/Datepicker/index.html");
		
		//below logic will work if month and year together
		String targetMonthAndYear = "November 2028";
		String targetDay = "20";
		
		//click to open calendar box
		WebElement calendarBox = driver.findElement(By.id("datepicker"));
		calendarBox.click();
		
		while(true) {
			WebElement currentMonthAndYear = driver.findElement(By.xpath("//div[@class='datepicker-days']//th[@class='datepicker-switch']"));
			if(currentMonthAndYear.getText().equalsIgnoreCase(targetMonthAndYear)) {
				break;
			}
			
			else {
				WebElement nextBtn=driver.findElement(By.xpath("//div[@class='datepicker-days']//th[@class='next'][normalize-space()='»']"));
				nextBtn.click();
						
			}
		}
		
		//getting all date
		List<WebElement> date = driver.findElements(By.xpath("//td[@class='day']"));
		for(WebElement allDate:date) {
			if(allDate.getText().equalsIgnoreCase(targetDay)) {
				allDate.click();
				break;
			}
		}
		
		
	}

}
