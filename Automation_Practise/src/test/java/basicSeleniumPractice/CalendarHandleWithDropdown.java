package basicSeleniumPractice;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class CalendarHandleWithDropdown {

	public static void main(String[] args) {
		
		System.setProperty("webdriver.chrome.driver", ".\\Drivers\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().deleteAllCookies();
		driver.manage().window().maximize();
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(50));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(50));

		driver.get("https://testautomationpractice.blogspot.com/#");
		
		
		//below logic will work 
		//if there is drop down
		// if year & month under select tag
		
		String year = "2027";
		String month = "Feb";
		String day = "20";
		
		// click on calendar & date will pop up
		WebElement clkOnCalBox =driver.findElement(By.xpath("//input[@id='txtDate']"));
		clkOnCalBox.click();
		
		//select month
		WebElement selectMonth =driver.findElement(By.xpath("//select[@aria-label='Select month']"));
		Select monthDropdown = new Select(selectMonth);
		monthDropdown.selectByVisibleText(month);
		
		
		//select year
		WebElement selectYear =driver.findElement(By.xpath("//select[@aria-label='Select year']"));
		Select yearDropdwon = new Select(selectYear);
		yearDropdwon.selectByVisibleText(year);
		
		//getting all date
		List<WebElement> date =driver.findElements(By.xpath("//table[@class='ui-datepicker-calendar']//tr//td//a"));

		for(WebElement allDate:date) {
			if(allDate.getText().equalsIgnoreCase(day)) {
				allDate.click();
				break;
				
			}
			
		}
		
		
		
		
		
		
		
		
		

	}

}
