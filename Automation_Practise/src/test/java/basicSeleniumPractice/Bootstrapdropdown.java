package basicSeleniumPractice;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class Bootstrapdropdown {

	public static void main(String[] args) throws InterruptedException {
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--guest");
		
		System.setProperty("webdriver.chrome.driver", ".\\Drivers\\chromedriver.exe");
		WebDriver driver = new ChromeDriver(options);
		driver.manage().deleteAllCookies();
		driver.manage().window().maximize();
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(50));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(50));
		
		
		driver.get("https://www.hdfc.bank.in/");

/*
		//selecting single option
		WebElement dropdown = driver.findElement(By.xpath("//div[contains(text(),'Select Product Type')]"));
		dropdown.click();
		
		WebElement seDropdown = driver.findElement(By.xpath("//a[@title='Credit Cards']"));
		seDropdown.click();
*/		
		//selecting  options based on condition
		
		WebElement dropdown = driver.findElement(By.xpath("//div[contains(text(),'Select Product Type')]"));
		dropdown.click();
		
		List<WebElement> dropdownList = driver.findElements(By.xpath("//ul[@class='options']//li"));
		JavascriptExecutor js = (JavascriptExecutor) driver;
		
		for(WebElement list:dropdownList) {
			String listTxt = list.getText();
			if(listTxt.equalsIgnoreCase("Invest")) {
				js.executeScript("arguments[0].scrollIntoView(true);", list);
				list.click();
				break;
			}
		}
		
		driver.quit();

	}

}
