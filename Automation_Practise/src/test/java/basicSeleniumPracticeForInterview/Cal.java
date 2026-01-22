package basicSeleniumPracticeForInterview;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;

public class Cal {

	public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webdriver.edge.driver", ".\\Drivers\\msedgedriver.exe");
		WebDriver driver = new EdgeDriver();
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(50));
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(50));
		driver.manage().window().maximize();
		
		driver.get("https://webdriveruniversity.com/Datepicker/index.html");
	
/*
		//one type of callender
		//click on calander box to open
		WebElement calBox= driver.findElement(By.xpath("//input[@id='txtDate']"));
		calBox.click();
		
		
		//select month
		String targetMnth = "Jul";
		WebElement currentMnth= driver.findElement(By.xpath("//select[@aria-label='Select month']"));
		Select selMonth = new Select(currentMnth);
		selMonth.selectByVisibleText(targetMnth);
		
		//Select year
		String targetYear ="2030";
		WebElement currentYear = driver.findElement(By.xpath("//select[@aria-label='Select year']"));
		Select selYear = new Select(currentYear);
		selYear.selectByVisibleText(targetYear);
		
		//select date
		String targetDate ="19";
		//getting all date
		List<WebElement> date =driver.findElements(By.xpath("//table[@class='ui-datepicker-calendar']//td//a"));
		for(WebElement allDate:date) {
			if(allDate.getText().equalsIgnoreCase(targetDate)) {
				allDate.click();
			}
		}
		
*/
		//second type of calendar
		//click box to open calender
		WebElement calBox = driver.findElement(By.xpath("//input[@type='text']"));
		calBox.click();
		
		//getting current month year xpath
		String targetYear ="July 2030";
		WebElement currentMY= driver.findElement(By.xpath("//div[@class='datepicker-days']//th[@class='datepicker-switch']"));
		
		while(true) {
			if(currentMY.getText().equalsIgnoreCase(targetYear)) {
				break;
			}
			else {
				WebElement nxtBtn = driver.findElement(By.xpath("//div[@class='datepicker-days']//th[@class='next'][normalize-space()='»']"));
				nxtBtn.click();
				
			}
		}
		
		//getting date
		String targetDate ="19";
		List<WebElement> date = driver.findElements(By.xpath("//td[@class='day']"));
		for(WebElement allDate:date) {
			if(allDate.getText().equalsIgnoreCase(targetDate)) {
				allDate.click();
				break;
			}
		}
		
		
		
		
		
	}

}
