package basicSelenium;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class CalendarHandle {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", ".\\Drivers\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().deleteAllCookies();
		driver.manage().window().maximize();
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(50));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(50));
/*	
		driver.get("https://testautomationpractice.blogspot.com/#");
		
		// method 1 using send key if date picker allow enter some date 
		//driver.findElement(By.xpath("//input[@id='datepicker']")).sendKeys("01/01/2026");
		
		
		//this logic going to work for future and past date as long there is drop down & futute date is selectable	
		String year = "2035";
		String mnt = "Dec";
		String day = "31";
		
		driver.findElement(By.xpath("//input[@id='txtDate']")).click();
		//select month
		WebElement selmnt = driver.findElement(By.xpath("//select[@class='ui-datepicker-month']"));
		Select mntDropdown = new Select(selmnt);
		mntDropdown.selectByVisibleText(mnt);
		
		//Select year 
		WebElement selYear = driver.findElement(By.xpath("//select[@class='ui-datepicker-year']"));
		Select yearDropdown = new Select(selYear);
		yearDropdown.selectByVisibleText(year);
		
		//getting all date
		List<WebElement> allDate = driver.findElements(By.xpath("//table[@class='ui-datepicker-calendar']//tr//td//a"));
		
		for(WebElement date:allDate)
		{
			if(date.getText().equalsIgnoreCase(day)) {
				date.click();
			}
		}
		
*/
		
		
		// another calender handle when we have arrow to click on next to select future date
/*		
		driver.get("https://jqueryui.com/datepicker/");
		String year = "2027";
		String mnt = "February";
		String day = "10";
		
		driver.switchTo().frame(0);
		
		driver.findElement(By.xpath("//input[@id='datepicker']")).click();
		
		//select month & year
		while(true) {
			String currentMnt = driver.findElement(By.xpath("//span[@class='ui-datepicker-month']")).getText();
			String currentYear = driver.findElement(By.xpath("//span[@class='ui-datepicker-year']")).getText();
			if(currentMnt.equalsIgnoreCase(mnt) && currentYear.equalsIgnoreCase(year))
			{
				break;
			}
			
			//to click on next to select future date
			driver.findElement(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-e']")).click();
		}
		
		//selecting date
		List<WebElement> allDate = driver.findElements(By.xpath("//table[@class='ui-datepicker-calendar']//tbody//tr//td//a"));
		for(WebElement date:allDate) {
			
			if(date.getText().equalsIgnoreCase(day)) {
				date.click();
			}
		}
		
*/
		
		
		
     driver.get("https://testautomationpractice.blogspot.com/#");

		//this logic going to work for future and past date as long there is drop down & futute date is selectable	
		String year = "2029";
		String mnt = "Feb";
		String day = "21";
		
		
        driver.findElement(By.xpath("//input[@id='txtDate']")).click();
		//When we need to select future date but Month & Year under select tag, we can use below logic
		//select month & year
		while(true) {
			
			WebElement selmnt = driver.findElement(By.xpath("//select[@class='ui-datepicker-month']"));
			String currentMnt = new Select(selmnt).getFirstSelectedOption().getText();
			
			WebElement selYear = driver.findElement(By.xpath("//select[@class='ui-datepicker-year']"));
			String currentYear =new Select(selYear).getFirstSelectedOption().getText();
			
			if(currentMnt.contains(mnt) && currentYear.contains(year))
			{
				break;
			}
			else
			{
				//to click on next to select future date
				driver.findElement(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-e']")).click();
			}
		}
		
		//selecting date
		List<WebElement> allDate = driver.findElements(By.xpath("//table[@class='ui-datepicker-calendar']//tbody//tr//td//a"));
		for(WebElement date:allDate) {
			
			if(date.getText().equalsIgnoreCase(day)) {
				date.click();
			}
		}
		
	}

}
