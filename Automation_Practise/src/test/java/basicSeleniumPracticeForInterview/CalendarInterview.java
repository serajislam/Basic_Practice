package basicSeleniumPracticeForInterview;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;

public class CalendarInterview {

	public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webdriver.edge.driver", ".\\Drivers\\msedgedriver.exe");
		WebDriver driver = new EdgeDriver();
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(50));
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(50));
		driver.manage().window().maximize();
		
		driver.get("https://webdriveruniversity.com/Datepicker/index.html");
		
		
/*
		driver.get("https://testautomationpractice.blogspot.com/");
		WebElement clkOnCalBox = driver.findElement(By.id("txtDate"));
		clkOnCalBox.click();
		
		
		String extMonth = "Jul";
		String extYear = "2030";
		String extDate = "19";
		
		//select month
		WebElement month = driver.findElement(By.xpath("//select[@class='ui-datepicker-month']"));
		Select selMonth = new Select(month);
		selMonth.selectByVisibleText(extMonth);
		
		//select year
		WebElement year = driver.findElement(By.xpath("//select[@class='ui-datepicker-year']"));
		Select selYear = new Select(year);
		selYear.selectByVisibleText(extYear);
		
		List<WebElement> date = driver.findElements(By.xpath("//table[@class='ui-datepicker-calendar']/tbody/tr/td/a"));
		for(WebElement allDate:date) {
			if(allDate.getText().equals(extDate)) {
				allDate.click();
				break;
			}
		}
		
*/
		
		String expMonthAndYear = "July 2030";
		String extDate = "19";
		WebElement clkOnCalBox = driver.findElement(By.id("datepicker"));
		clkOnCalBox.click();
		
		while(true) {
			WebElement monthAndYear =driver.findElement(By.xpath("//div[@class='datepicker-days']//th[@class='datepicker-switch']"));
			if(monthAndYear.getText().equals(expMonthAndYear)) {
				break;
			}
			else {
				WebElement nextBtn = driver.findElement(By.xpath("//div[@class='datepicker-days']//th[@class='next']"));
				nextBtn.click();
			}
		}
		
		List<WebElement> date = driver.findElements(By.xpath("//div[@class='datepicker-days']//td[@class='day']"));
		for(WebElement allDate:date) {
			if(allDate.getText().equals(extDate)) {
				allDate.click();
				break;
			}
		}
		
	}

}
