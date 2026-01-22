package basicSeleniumPractice;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FlightCalendarHandle {

	public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webdriver.chrome.driver", ".\\Drivers\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().deleteAllCookies();
		driver.manage().window().maximize();
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(50));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(50));

		driver.get("https://www.emirates.com/us/english/");
		
		driver.findElement(By.xpath("//button[@id='onetrust-accept-btn-handler']")).click();
		WebElement arrivalAirport = driver.findElement(By.xpath("//div[@class='grid__item medium--one-half']//div[@data-aria-search-id='search-flight-arrival']"));
		WebElement arrivalAirportsend = driver.findElement(By.xpath("//input[@name='Arrival Airport']"));
		
		//input[@name='Arrival Airport']
		arrivalAirport.click();
		Thread.sleep(5000);
		//arrivalAirportsend.sendKeys("Dhaka (DAC)" + Keys.ENTER);
		arrivalAirportsend.sendKeys("Dhaka (DAC)");
		
		WebElement suggesion = driver.findElement(By.xpath("//p[@data-location-value='Dhaka']"));
		suggesion.click();
		
		//select start date
		String startMonth = "July";
		String startYear = "2026";
		String startDay = "19";
		
		while(true) {
			WebElement currentMnt = driver.findElement(By.xpath("//div[@class='ek-datepicker__column-label label-month']"));
			WebElement currentYear = driver.findElement(By.xpath("//div[@class='ek-datepicker__column-label label-year']"));
			//String cleantMntAndYear = currentMntAndYear.replace("\n", " ").trim();
			
			if(currentMnt.getText().equalsIgnoreCase(startMonth) && currentYear.getText().equalsIgnoreCase(startYear))  {
				break;
			}
			
			// to click on next to select future date
			WebElement nextBtn = driver.findElement(By.xpath("//eol-calendar[contains(@title,'Please choose your departure date.')]//button[contains(@class,'ek-datepicker__button ek-datepicker__button--next icon-arrow-right')][normalize-space()='Next month']"));
			nextBtn.click();
	
		}
		// selecting date
		List<WebElement> allDates = driver.findElements(By.xpath("//td[contains(@class, 'ek-datepicker__day')]/button"));
		for(WebElement date:allDates) {
			
			if(date.getText().equalsIgnoreCase(startDay)) {
				date.click();
				break;
			}
		}
		
		// Select end date 
		String endMonth = "July";
		String endYear = "2026";
		String endDay = "31";
		
		while(true) {
			WebElement currentMnt = driver.findElement(By.xpath("//div[@class='ek-datepicker__column-label label-month']"));
			WebElement currentYear = driver.findElement(By.xpath("//div[@class='ek-datepicker__column-label label-year']"));
			//String cleantMntAndYear = currentMntAndYear.replace("\n", " ").trim();
			
			if(currentMnt.getText().equalsIgnoreCase(endMonth) && currentYear.getText().equalsIgnoreCase(endYear))  {
				break;
			}
			
			// to click on next to select future date
			WebElement nextBtn = driver.findElement(By.xpath("//eol-calendar[contains(@title,'Please choose your departure date.')]//button[contains(@class,'ek-datepicker__button ek-datepicker__button--next icon-arrow-right')][normalize-space()='Next month']"));
			nextBtn.click();
	
		}
		// selecting date
		List<WebElement> endAllDates = driver.findElements(By.xpath("//td[contains(@class, 'ek-datepicker__day')]/button"));
		for(WebElement date:endAllDates) {
			
			if(date.getText().equalsIgnoreCase(endDay)) {
				date.click();
				break;
			}
		}
		
		driver.findElement(By.xpath("//span[@class='js-toggle-text icon icon-chevron-up']")).click();
		driver.findElement(By.xpath("//form[contains(@method,'post')]//button[contains(@type,'submit')]")).click();
		
		System.out.println(driver.findElement(By.xpath("//h1[normalize-space()='Choose your outbound flight']")).getText());
		
		
		
		
		
	}

}
